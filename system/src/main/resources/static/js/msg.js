// 管理页面的弹出框功能
let hideTimer = null;

function showPopup() {
    const popup = document.querySelector('.account-popover');
    clearTimeout(hideTimer);
    popup.classList.add('active');
}

function startHideTimer() {
    hideTimer = setTimeout(() => {
        document.querySelector('.account-popover').classList.remove('active');
    }, 100);
}

function clearHideTimer() {
    clearTimeout(hideTimer);
}

// 页面跳转动画逻辑
document.querySelectorAll('.nav-item a, .account-popover a').forEach(link => {
    link.addEventListener('click', (e) => {
        e.preventDefault();
        const targetUrl = link.href;

        // 添加滑动效果
        document.querySelector('.content').classList.add('slide-out');

        // 等待动画完成后再跳转
        setTimeout(() => {
            window.location.href = targetUrl;
        }, 300);
    });
});

// 页面加载时的滑动效果
document.addEventListener('DOMContentLoaded', () => {
    const content = document.querySelector('.content');
    content.style.transform = 'translateX(100%)';
    setTimeout(() => {
        content.style.transform = 'translateX(0)';
    }, 10);
});

window.onload = function() {
    const errorElement = document.getElementById('error');
    const successElement = document.getElementById('success');

    function createAlertBox(element, bgColor) {
        if (element && element.textContent) {
            const alertBox = document.createElement('div');
            alertBox.textContent = element.textContent;

            alertBox.style.cssText = `
                position: fixed;
                top: 20px;
                left: 50%;
                transform: translateX(-50%);
                padding: 12px 24px;
                background: ${bgColor};
                color: #ffffff;
                border-radius: 8px;
                font-size: 16px;
                box-shadow: 0 4px 16px rgba(0, 0, 0, 0.2);
                z-index: 1001;
                opacity: 0;
                animation: fadeIn 0.3s ease-in forwards;
            `;

            setTimeout(() => {
                alertBox.style.animation = 'fadeOut 0.3s ease-out forwards';
                setTimeout(() => alertBox.remove(), 300);
            }, 2700);

            const style = document.createElement('style');
            if (!document.querySelector('style[data-alert]')) {
                style.setAttribute('data-alert', '');
                style.textContent = `
                    @keyframes fadeIn {
                        to { opacity: 1; top: 30px; }
                    }
                    @keyframes fadeOut {
                        to { opacity: 0; top: 20px; }
                    }
                `;
                document.head.appendChild(style);
            }

            document.body.appendChild(alertBox);
        }
    }

    createAlertBox(errorElement, '#ff4d4f'); // 错误提示红色
    createAlertBox(successElement, '#0069d9'); // 成功提示蓝色
}