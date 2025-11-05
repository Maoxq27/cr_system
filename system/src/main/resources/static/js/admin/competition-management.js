document.addEventListener('DOMContentLoaded', function() {

    function formatDateTime(date) {
        const year = date.getFullYear();
        const month = String(date.getMonth() + 1).padStart(2, '0');
        const day = String(date.getDate()).padStart(2, '0');
        const hours = String(date.getHours()).padStart(2, '0');
        const minutes = String(date.getMinutes()).padStart(2, '0');
        return `${year}-${month}-${day} ${hours}:${minutes}`;
    }

    // 解析日期字符串为Date对象
    function parseDate(dateString) {
        const [datePart, timePart] = dateString.split(' ');
        const [year, month, day] = datePart.split('-');
        const [hours, minutes] = timePart.split(':');
        return new Date(year, month - 1, day, hours, minutes, 0);
    }

    // 确定比赛状态
    function determineCompetitionState(startTime, endTime, regStartTime, deadlineTime) {
        const now = new Date();
        const formattedNow = formatDateTime(now);

        const nowDate = parseDate(formattedNow);
        const startTimeDate = parseDate(startTime);
        const endTimeDate = parseDate(endTime);
        const regStartTimeDate = parseDate(regStartTime);
        const deadlineTimeDate = parseDate(deadlineTime);

        const date1 = new Date(nowDate);
        const date2 = new Date(startTimeDate);
        const date3 = new Date(endTimeDate);
        const date4 = new Date(regStartTimeDate);
        const date5 = new Date(endTimeDate);

        if (date1 < date4){
            return { text: '未开始', class: 'state-noStart' };
        }else if (date1 > date4 && date1 < date5){
            return { text: '报名中', class: 'state-registering' };
        }else if (date1 > date5 && date1 < date2){
            return { text: '报名截止，未开始', class: 'state-closed' };
        }else if (date1 > date2 && date1 < date3){
            return { text: '进行中', class: 'state-ongoing' };
        }else {
            return { text: '已结束', class: 'state-ended' };
        }

    }

    // 更新所有比赛状态
    function updateAllCompetitionStates() {
        const compItems = document.querySelectorAll('.comp-item');

        compItems.forEach(item => {
            const startTimeElem = item.querySelector('.start-time');
            const endTimeElem = item.querySelector('.end-time');
            const regStartTimeElem = item.querySelector('.reg-start-time')
            const deadlineTimeElem = item.querySelector('.deadline-time');
            const stateTextElem = item.querySelector('.state-text');


            if (startTimeElem && endTimeElem && deadlineTimeElem && stateTextElem && regStartTimeElem) {
                const startTime = startTimeElem.textContent;
                const endTime = endTimeElem.textContent;
                const regStartTime = regStartTimeElem.textContent;
                const deadlineTime = deadlineTimeElem.textContent;

                const state = determineCompetitionState(startTime, endTime, regStartTime, deadlineTime);

                // 移除所有状态类
                stateTextElem.classList.remove(
                    'state-registering',
                    'state-ongoing',
                    'state-ended',
                    'state-upcoming',
                    'state-closed'
                );

                // 添加新状态类
                stateTextElem.classList.add(state.class);

                // 更新状态文本
                stateTextElem.textContent = state.text;
            }
        });
    }

    // 初始化状态更新
    updateAllCompetitionStates();

    // 每分钟更新一次比赛状态
    setInterval(updateAllCompetitionStates, 60000);

    // 筛选功能
    const statusFilter = document.getElementById('statusFilter');
    if (statusFilter) {
        statusFilter.addEventListener('change', function() {
            const selectedStatus = this.value;
            const compItems = document.querySelectorAll('.comp-item');

            compItems.forEach(item => {
                const statusBadge = item.querySelector('.status-badge');
                if (statusBadge) {
                    const statusText = statusBadge.textContent.trim();

                    if (selectedStatus === 'ALL' ||
                        (selectedStatus === 'WAIT' && statusText === '待审核') ||
                        (selectedStatus === 'PASS' && statusText === '已通过') ||
                        (selectedStatus === 'REFUSE' && statusText === '已拒绝')) {
                        item.style.display = '';
                    } else {
                        item.style.display = 'none';
                    }
                }
            });
        });
    }
});

document.addEventListener('DOMContentLoaded', function (){
    const modal = document.getElementById('editModal');
    const closeBtn = document.querySelector('.btn-cancel')
    const editBtns = document.querySelectorAll('.btn-edit');

    function formatDateTimeForInput(dateTimeString) {
        if (!dateTimeString) return '';

        // 移除时区信息（Z或+00:00等）
        let formatted = dateTimeString.replace('Z', '').split('+')[0];

        // 如果包含秒或毫秒，移除它们
        if (formatted.includes(':')) {
            const parts = formatted.split(':');
            if (parts.length > 2) {
                formatted = `${parts[0]}:${parts[1]}`;
            }
        }

        return formatted;
    }

    editBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            const compId = this.dataset.compid;
            const name = this.dataset.name;
            const description = this.dataset.description;
            const organizer = this.dataset.organizer;
            const location = this.dataset.location;
            const startTime = this.dataset.starttime;
            const endTime = this.dataset.endtime;
            const regStartTIme = this.dataset.regstarttime;
            const deadlineTime = this.dataset.deadlinetime;
            const maxTeams = this.dataset.maxteams;

            // 填充表单数据
            document.getElementById('compId').value = compId;
            document.getElementById('name').value = name;
            document.getElementById('description').value = description;
            document.getElementById('organizer').value = organizer;
            document.getElementById('location').value = location;
            document.getElementById('startTime').value = startTime;
            document.getElementById('endTime').value = endTime;
            document.getElementById('registrationStartTime').value = regStartTIme;
            document.getElementById('registrationDeadline').value = deadlineTime;
            document.getElementById('maxTeams').value = maxTeams;

            // 显示模态框
            modal.style.display = 'block';
        });
    });

    // 关闭模态框
    closeBtn.addEventListener('click', function() {
        modal.style.display = 'none';
    });

    // 点击模态框外部关闭
    window.addEventListener('click', function(event) {
        if (event.target === modal) {
            modal.style.display = 'none';
        }
    });

})

document.addEventListener('DOMContentLoaded', function (){
    const modal = document.getElementById('editModal');
    const addBtn = document.querySelector('.btn-add')

    const compIdInput = document.getElementById('compId');

    compIdInput.type = 'text'

    addBtn.addEventListener('click', function (){

        compIdInput.value = this.dataset.newcompid

        modal.style.display = 'block'
    });
})