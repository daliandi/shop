/**
 * app.js - 主应用逻辑
 * 功能：实现商品列表的分页查询和分类筛选
 */

class ProductApp {
    constructor() {
        this.currentPage = 1;
        this.pageSize = 8;
        this.currentCategory = '';
        this.totalPages = 1;
        this.isLoading = false;

        this.productListEl = document.getElementById('productList');
        this.loadingEl = document.getElementById('loading');
        this.prevBtnEl = document.getElementById('prevBtn');
        this.nextBtnEl = document.getElementById('nextBtn');
        this.currentPageEl = document.getElementById('currentPage');
        this.totalPagesEl = document.getElementById('totalPages');
        this.categorySelectEl = document.getElementById('category');
        this.requestLogEl = document.getElementById('requestLog');

        this.init();
    }

    init() {
        request.setRequestLogger(this.logRequest.bind(this));
        this.bindEvents();
        this.loadCategories();
        this.loadProducts();
    }

    bindEvents() {
        this.prevBtnEl.addEventListener('click', () => {
            if (this.currentPage > 1 && !this.isLoading) {
                this.currentPage--;
                this.loadProducts();
            }
        });

        this.nextBtnEl.addEventListener('click', () => {
            if (this.currentPage < this.totalPages && !this.isLoading) {
                this.currentPage++;
                this.loadProducts();
            }
        });

        this.categorySelectEl.addEventListener('change', (e) => {
            this.currentCategory = e.target.value;
            this.currentPage = 1;
            this.loadProducts();
        });
    }

    async loadCategories() {
        try {
            const response = await ProductAPI.getCategories();
            if (response.code === 200) {
                this.renderCategories(response.data);
            }
        } catch (error) {
            console.error('加载分类失败:', error);
        }
    }

    renderCategories(categories) {
        const options = categories.map(cat =>
            `<option value="${cat.id}">${cat.icon} ${cat.name}</option>`
        ).join('');

        this.categorySelectEl.innerHTML = '<option value="">全部分类</option>' + options;
    }

    async loadProducts() {
        if (this.isLoading) return;

        this.isLoading = true;
        this.showLoading();

        try {
            const params = {
                page: this.currentPage,
                pageSize: this.pageSize
            };

            if (this.currentCategory) {
                params.categoryId = this.currentCategory;
            }

            const response = await ProductAPI.getProducts(params);

            if (response.code === 200) {
                this.renderProducts(response.data.list);
                this.updatePagination(response.data.pagination);
            } else {
                throw new Error(response.message || '加载失败');
            }
        } catch (error) {
            console.error('加载商品失败:', error);
            this.showError(error.message);
        } finally {
            this.isLoading = false;
            this.hideLoading();
        }
    }

    renderProducts(products) {
        if (products.length === 0) {
            this.productListEl.innerHTML = `
                <div class="no-data">
                    <p>暂无商品数据</p>
                </div>
            `;
            return;
        }

        const html = products.map(product => `
            <div class="product-card">
                <div class="product-image">
                    <img src="${product.image || 'https://picsum.photos/200/200'}" alt="${product.name}" />
                </div>
                <div class="product-name" title="${product.name}">${product.name}</div>
                <div class="product-category">${product.categoryName || '未分类'}</div>
                <div class="product-price">¥${product.price.toFixed(2)}</div>
                <div class="product-stock">库存: ${product.stock}件</div>
            </div>
        `).join('');

        this.productListEl.innerHTML = html;
    }

    updatePagination(pagination) {
        this.currentPage = pagination.page;
        this.totalPages = pagination.totalPages;

        this.currentPageEl.textContent = this.currentPage;
        this.totalPagesEl.textContent = this.totalPages;

        this.prevBtnEl.disabled = !pagination.hasPrev;
        this.nextBtnEl.disabled = !pagination.hasNext;
    }

    showLoading() {
        this.loadingEl.classList.add('show');
        this.productListEl.style.opacity = '0.5';
    }

    hideLoading() {
        this.loadingEl.classList.remove('show');
        this.productListEl.style.opacity = '1';
    }

    showError(message) {
        this.productListEl.innerHTML = `
            <div class="error-message">
                <p>❌ ${message}</p>
                <button onclick="app.loadProducts()">重试</button>
            </div>
        `;
    }

    logRequest(logData) {
        const logItem = document.createElement('div');
        logItem.className = 'log-item';

        const statusClass = logData.status === 'success' ? 'success' : 'error';
        const statusText = logData.status === 'success' ? '成功' : '失败';

        logItem.innerHTML = `
            <div class="timestamp">⏰ ${logData.timestamp}</div>
            <div class="url">📡 ${logData.method} ${logData.url}</div>
            <div class="params">📋 参数: ${JSON.stringify(logData.params)}</div>
            <div>
                <span class="status ${statusClass}">${statusText}</span>
                <span style="margin-left: 10px; color: #666;">耗时: ${logData.duration}ms</span>
            </div>
        `;

        this.requestLogEl.insertBefore(logItem, this.requestLogEl.firstChild);

        while (this.requestLogEl.children.length > 10) {
            this.requestLogEl.removeChild(this.requestLogEl.lastChild);
        }
    }
}

const app = new ProductApp();