// 导航菜单功能
document.querySelectorAll('.nav-item').forEach(item => {
    item.addEventListener('click', function() {
        // 移除其他项目的活动状态
        document.querySelectorAll('.nav-item').forEach(el => {
            el.classList.remove('active');
        });

        // 添加当前项目的活动状态
        this.classList.add('active');
    });
});

// 操作按钮效果
document.querySelectorAll('.action-btn').forEach(btn => {
    btn.addEventListener('mouseover', function() {
        if(this.classList.contains('edit-btn')) {
            this.style.background = 'rgba(52, 152, 219, 0.2)';
        } else if(this.classList.contains('delete-btn')) {
            this.style.background = 'rgba(231, 76, 60, 0.2)';
        }
    });

    btn.addEventListener('mouseout', function() {
        if(this.classList.contains('edit-btn')) {
            this.style.background = 'rgba(52, 152, 219, 0.1)';
        } else if(this.classList.contains('delete-btn')) {
            this.style.background = 'rgba(231, 76, 60, 0.1)';
        }
    });
});