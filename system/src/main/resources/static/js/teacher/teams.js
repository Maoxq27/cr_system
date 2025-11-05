document.addEventListener("DOMContentLoaded", function() {
    const addMemberModal = document.getElementById("addMemberModal");
    const addTeamModal = document.getElementById("addTeamModal")
    const addBtns = document.querySelectorAll(".add-btn")
    const addTeamBtn = document.querySelector(".addTeam-btn")

    const changeTeamNameModal = document.getElementById("ChangeTeamNameModal")
    const changeNameBtns = document.querySelectorAll(".change-teamName-btn")

    const changeMemberModal = document.getElementById("changeMemberModal")
    const changeMemberBtns = document.querySelectorAll(".change-btn")

    const cancelMemberModalBtn = document.querySelector(".cancelMemberModal-Btn")
    const cancelTeamModalBtn = document.querySelector(".cancelTeamModal-Btn")
    const cancelChangeTeamNameBtn = document.querySelector(".cancelTeamName-Btn")
    const cancelChangeMemberBtn = document.querySelector(".cancelChangeMemberModal-Btn")



    addBtns.forEach(btn => {
        btn.addEventListener("click", function() {
            document.getElementById('teamId').textContent = this.dataset.teamid
            document.getElementById('teamName').textContent = this.dataset.teamname

            addMemberModal.style.display = "block"
        })
    });

    changeNameBtns.forEach(btn =>{
        btn.addEventListener('click', function() {
            document.getElementById('id').value = this.dataset.id;
            document.getElementById('newName').value = this.dataset.name;
            changeTeamNameModal.style.display = "block"
        })
    });

    changeMemberBtns.forEach(btn => {
        btn.addEventListener("click", function() {
            document.getElementById('oldUserId').textContent = this.dataset.id;
            document.getElementById("oldUserName").textContent = this.dataset.name;
            document.getElementById('member-teamId').textContent = this.dataset.teamid;
            changeMemberModal.style.display = "block"
        })
    })

    addTeamBtn.addEventListener("click", function() {
        addTeamModal.style.display = "block"
    });

    cancelMemberModalBtn.addEventListener("click", function() {
        addMemberModal.style.display = "none"
    });

    cancelChangeTeamNameBtn.addEventListener("click", function() {
        changeTeamNameModal.style.display = "none"
    })

    cancelTeamModalBtn.addEventListener("click", function() {
        addTeamModal.style.display = "none"
    });

    cancelChangeMemberBtn.addEventListener("click", function() {
        changeMemberModal.style.display = "none"
    })

    window.addEventListener('click', function(event) {
        if (event.target === addTeamModal || event.target === addMemberModal || event.target === changeTeamNameModal || event.target === changeMemberModal) {
            addTeamModal.style.display = "none"
            addMemberModal.style.display = "none"
            changeTeamNameModal.style.display = "none"
            changeMemberModal.style.display = "none"
        }
    });
});

document.addEventListener('DOMContentLoaded', function() {
    const clearAllBtn = document.getElementById('clearAllBtn');
    const confirmBtn = document.getElementById('confirmBtn');
    const cancelBtn = document.getElementById('cancelMemberModal-Btn');
    const memberCheckboxes = document.querySelectorAll('.member-checkbox');
    const selectedCountSpan = document.getElementById('selectedCount');

    const ChangeConfirmBtn = document.getElementById('c-confirmBtn')
    const memberChoices = document.querySelectorAll('.c-member-checkbox')

    function updateSelectedCount() {
        let selectedCount = 0;
        memberCheckboxes.forEach(checkbox => {
            if (checkbox.checked) {
                selectedCount++;
            }
        });
        selectedCountSpan.textContent = selectedCount;
    }

    function clearAllSelections() {
        memberCheckboxes.forEach(checkbox => {
            checkbox.checked = false;
        });
        updateSelectedCount();
    }

    clearAllBtn.addEventListener('click', clearAllSelections);

    memberCheckboxes.forEach(checkbox => {
        checkbox.addEventListener('change', updateSelectedCount);
    });

    cancelBtn.addEventListener('click', function() {
        clearAllSelections();
    });

    confirmBtn.addEventListener('click', function() {
        const teamId = document.getElementById('teamId').textContent;

        const selectedMembers = [];
        memberCheckboxes.forEach(checkbox => {
            if (checkbox.checked) {
                selectedMembers.push(checkbox.dataset.id);
            }
        });

        document.getElementById('form-teamId').value = teamId;
        document.getElementById('form-Members').value = selectedMembers.join(',');


    });

    ChangeConfirmBtn.addEventListener('click', function() {
        const oldId = document.getElementById('oldUserId').textContent;
        const teamId = document.getElementById('member-teamId').textContent;
        const newId = []
        memberChoices.forEach(checkbox => {
            if (checkbox.checked){
                newId.push(checkbox.dataset.id);
            }
        });

        document.getElementById('c-form-teamId').value = teamId
        document.getElementById('form-oldId').value = oldId;
        document.getElementById('form-newId').value = newId;
    })
});