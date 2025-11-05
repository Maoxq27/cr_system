document.addEventListener('DOMContentLoaded', function() {
    const studentModal = document.getElementById('StudentModal')
    const studentCloseBtn = document.querySelector('.s-btn-cancel')
    const studentEditBtns = document.querySelectorAll('.s-btn-view')

    studentEditBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            const userId = this.dataset.userid;
            const name = this.dataset.name;
            const stuId = this.dataset.stuid;
            const major = this.dataset.major;
            const grade = this.dataset.grade;
            const phone = this.dataset.phone;
            const email = this.dataset.email;
            const registerTime = this.dataset.registertime;

            document.getElementById('s-userId').value = userId;
            document.getElementById('s-name').value = name;
            document.getElementById('stuId').value = stuId;
            document.getElementById('major').value = major;
            document.getElementById('grade').value = grade;
            document.getElementById('s-phone').value = phone;
            document.getElementById('s-email').value = email;
            document.getElementById('s-registerTime').value = registerTime;

            studentModal.style.display = 'flex'
        });
    });

    studentCloseBtn.addEventListener('click', function() {
        studentModal.style.display = 'none'
    });

    window.addEventListener('click', function(event) {
        if (event.target === studentModal) {
            studentModal.style.display = 'none';
        }
        if (event.target === teacherModal){
            teacherModal.style.display = 'none';
        }
    });

    const teacherModal = document.getElementById('TeacherModal')
    const teacherCloseBtn = document.querySelector('.t-btn-cancel')
    const teacherEditBtns = document.querySelectorAll('.t-btn-view')

    teacherEditBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            const userId = this.dataset.userid;
            const name = this.dataset.name;
            const thId = this.dataset.thid;
            const department = this.dataset.department
            const phone = this.dataset.phone;
            const email = this.dataset.email;
            const registerTime = this.dataset.registertime;

            document.getElementById('t-userId').value = userId;
            document.getElementById('t-name').value = name;
            document.getElementById('thId').value = thId;
            document.getElementById('department').value = department;
            document.getElementById('t-phone').value = phone;
            document.getElementById('t-email').value = email;
            document.getElementById('t-registerTime').value = registerTime;

            teacherModal.style.display = 'flex'
        });
    });

    teacherCloseBtn.addEventListener('click', function() {
        teacherModal.style.display = 'none'
    });

});

document.addEventListener('DOMContentLoaded', function (){
    const studentModal = document.getElementById('StudentModal')
    const teacherModal = document.getElementById('TeacherModal')

    const addStudentBtn = document.querySelector('.add-student-btn')
    const addTeacherBtn = document.querySelector('.add-teacher-btn')

    const StudentUserIdInput = document.getElementById('s-userId')
    const TeacherUserIdInput = document.getElementById('t-userId')

    const StudentRegisterTimeInput = document.getElementById('s-registerTime')
    const TeacherRegisterTimeInput = document.getElementById('t-registerTime')

    const StudentEmail = document.getElementById('s-email')
    const TeacherEmail = document.getElementById('t-email')



    addStudentBtn.addEventListener('click', function() {
        StudentUserIdInput.type = 'text'
        TeacherUserIdInput.type = 'text'

        StudentUserIdInput.value = this.dataset.newstudentid
        StudentRegisterTimeInput.value = this.dataset.currenttime
        StudentEmail.value = this.dataset.newstudentid + '@student.com'
        studentModal.style.display = 'flex'
    })

    addTeacherBtn.addEventListener('click', function() {
        TeacherUserIdInput.value = this.dataset.newteacherid
        TeacherRegisterTimeInput.value = this.dataset.currenttime
        TeacherEmail.value = this.dataset.newteacherid + '@teacher.com'
        teacherModal.style.display = 'flex'
    })
})