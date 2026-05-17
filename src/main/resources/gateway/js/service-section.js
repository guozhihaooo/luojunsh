/**
 * 服务优势模块 - 自动在所有页面底部添加
 */
(function() {
    // 服务优势HTML模板
    const serviceSectionHTML = `
    <div class="service-section">
        <div class="section-title">
            <h2>服务优势</h2>
            <p>SERVICE ADVANTAGES</p>
            <div class="line"></div>
        </div>
        <div class="service-grid">
            <!-- 服务1: 免费报价 -->
            <div class="service-card">
                <div class="service-icon">
                    <i class="el-icon-price-tag" style="font-size: 60px; color: #409EFF;"></i>
                </div>
                <h3>免费报价</h3>
                <p>提供免费产品报价服务</p>
            </div>
            
            <!-- 服务2: 免费送货上门 -->
            <div class="service-card">
                <div class="service-icon">
                    <i class="el-icon-truck" style="font-size: 60px; color: #67C23A;"></i>
                </div>
                <h3>免费送货上门</h3>
                <p>全国范围内免费配送</p>
            </div>
            
            <!-- 服务3: 免费安装调试 -->
            <div class="service-card">
                <div class="service-icon">
                    <i class="el-icon-s-tools" style="font-size: 60px; color: #E6A23C;"></i>
                </div>
                <h3>免费安装调试</h3>
                <p>专业技术人员上门安装</p>
            </div>
            
            <!-- 服务4: 免费提供称重方案 -->
            <div class="service-card">
                <div class="service-icon">
                    <i class="el-icon-data-analysis" style="font-size: 60px; color: #F56C6C;"></i>
                </div>
                <h3>免费提供称重方案</h3>
                <p>定制化称重解决方案</p>
            </div>
            
            <!-- 服务5: 24小时售后服务 -->
            <div class="service-card">
                <div class="service-icon">
                    <i class="el-icon-service" style="font-size: 60px; color: #909399;"></i>
                </div>
                <h3>24小时售后服务</h3>
                <p>全天候技术支持保障</p>
            </div>
        </div>
    </div>`;

    // 页面加载完成后插入服务优势模块
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', insertServiceSection);
    } else {
        insertServiceSection();
    }

    function insertServiceSection() {
        // 找到Vue应用容器
        let container = document.querySelector('#home-app') ||
                        document.querySelector('#about-app') || 
                        document.querySelector('#combo-app') ||
                        document.querySelector('#app') || 
                        document.querySelector('.app-container');
        
        // 如果容器不存在，尝试找到body
        if (!container) {
            container = document.body;
        }
        
        // 如果已经有服务优势模块，则不重复添加
        if (container.querySelector('.service-section')) {
            return;
        }
        
        // 查找内容容器（优先找带style="height: auto"的div）
        let contentContainer = container.querySelector('div[style*="height: auto"]') ||
                               container.querySelector('div[style*="height:auto"]') ||
                               container.querySelector('.content-container') ||
                               container;
        
        // 如果内容容器就是body，直接插入到body
        if (contentContainer === document.body) {
            contentContainer = container;
        }
        
        // 创建临时容器
        const tempDiv = document.createElement('div');
        tempDiv.innerHTML = serviceSectionHTML.trim();
        
        // 插入到内容容器末尾
        contentContainer.appendChild(tempDiv.firstElementChild);
        
        // 通知父窗口调整iframe高度
        setTimeout(() => {
            try {
                if (window.parent && window.parent !== window) {
                    window.parent.postMessage({
                        type: 'resizeIframe',
                        height: document.body.scrollHeight
                    }, '*');
                }
            } catch (e) {
                console.log('无法通知父窗口');
            }
        }, 100);
    }
})();
