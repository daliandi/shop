/**
 * request.js - 异步请求工具封装
 * 功能：封装统一的HTTP请求方法，支持GET、POST等请求方式
 * 特性：
 * 1. 统一的请求配置
 * 2. 请求拦截器和响应拦截器
 * 3. Token自动携带
 * 4. 错误处理
 * 5. 请求日志记录
 */

class Request {
    constructor(config = {}) {
        this.baseURL = config.baseURL || 'http://localhost:8080';
        this.timeout = config.timeout || 10000;
        this.headers = config.headers || {
            'Content-Type': 'application/json'
        };

        this.requestInterceptors = [];
        this.responseInterceptors = [];
        this.requestLogger = null;
    }

    setRequestLogger(logger) {
        this.requestLogger = logger;
    }

    useRequestInterceptor(interceptor) {
        this.requestInterceptors.push(interceptor);
    }

    useResponseInterceptor(interceptor) {
        this.responseInterceptors.push(interceptor);
    }

    logRequest(logData) {
        if (this.requestLogger) {
            this.requestLogger(logData);
        }
    }

    async request(config) {
        const startTime = Date.now();
        const requestId = `req_${startTime}`;

        const finalConfig = {
            method: 'GET',
            ...config,
            headers: {
                ...this.headers,
                ...config.headers
            }
        };

        let url = finalConfig.url;
        if (this.baseURL && !url.startsWith('http')) {
            url = this.baseURL + url;
        }

        // 自动添加Token
        const token = localStorage.getItem('token');
        if (token) {
            finalConfig.headers['Authorization'] = 'Bearer ' + token;
        }

        let processedConfig = { ...finalConfig, url };
        for (const interceptor of this.requestInterceptors) {
            processedConfig = await interceptor(processedConfig);
        }

        const logData = {
            id: requestId,
            timestamp: new Date().toLocaleString(),
            method: processedConfig.method,
            url: processedConfig.url,
            params: processedConfig.params || processedConfig.data || {},
            status: 'pending',
            duration: 0
        };

        try {
            const response = await this.executeRequest(processedConfig);

            let processedResponse = response;
            for (const interceptor of this.responseInterceptors) {
                processedResponse = await interceptor(processedResponse);
            }

            logData.status = 'success';
            logData.duration = Date.now() - startTime;
            logData.response = processedResponse;
            this.logRequest(logData);

            return processedResponse;

        } catch (error) {
            logData.status = 'error';
            logData.duration = Date.now() - startTime;
            logData.error = error.message;
            this.logRequest(logData);

            throw error;
        }
    }

    async executeRequest(config) {
        return new Promise((resolve, reject) => {
            const xhr = new XMLHttpRequest();

            let url = config.url;
            if (config.method === 'GET' && config.params) {
                const params = new URLSearchParams(config.params);
                url += `?${params.toString()}`;
            }

            xhr.open(config.method, url, true);
            xhr.timeout = this.timeout;

            for (const key in config.headers) {
                xhr.setRequestHeader(key, config.headers[key]);
            }

            xhr.onload = function () {
                if (xhr.status >= 200 && xhr.status < 300) {
                    try {
                        const response = JSON.parse(xhr.responseText);
                        resolve(response);
                    } catch (e) {
                        resolve(xhr.responseText);
                    }
                } else if (xhr.status === 401) {
                    localStorage.removeItem('token');
                    localStorage.removeItem('user');
                    window.location.href = 'login.html';
                    reject(new Error('未授权，请重新登录'));
                } else {
                    reject(new Error(`HTTP Error: ${xhr.status}`));
                }
            };

            xhr.onerror = function () {
                reject(new Error('Network Error'));
            };

            xhr.ontimeout = function () {
                reject(new Error('Request Timeout'));
            };

            if (config.method === 'GET') {
                xhr.send();
            } else {
                xhr.send(JSON.stringify(config.data));
            }
        });
    }

    get(url, params = {}) {
        return this.request({
            method: 'GET',
            url,
            params
        });
    }

    post(url, data = {}) {
        return this.request({
            method: 'POST',
            url,
            data
        });
    }

    put(url, data = {}) {
        return this.request({
            method: 'PUT',
            url,
            data
        });
    }

    delete(url, params = {}) {
        return this.request({
            method: 'DELETE',
            url,
            params
        });
    }
}

const request = new Request({
    baseURL: 'http://localhost:8081',
    timeout: 10000
});

window.Request = Request;
window.request = request;