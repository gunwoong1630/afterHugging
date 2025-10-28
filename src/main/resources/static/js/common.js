const menuToggle = document.getElementById('menuToggle');
const mobileMenu = document.getElementById('mobileMenu');
const navLinks = mobileMenu.querySelectorAll('.nav-link');

menuToggle.addEventListener('click', function() {
    menuToggle.classList.toggle('active');
    mobileMenu.classList.toggle('active');
});

navLinks.forEach(function(link) {
    link.addEventListener('click', function() {
        menuToggle.classList.remove('active');
        mobileMenu.classList.remove('active');
    });
});

window.addEventListener('resize', function() {
    if (window.innerWidth > 768) {
        menuToggle.classList.remove('active');
        mobileMenu.classList.remove('active');
    }
});

// 사용자 드롭다운 메뉴
const userIcon = document.getElementById('userIcon');
const userDropdownMenu = document.getElementById('userDropdownMenu');
const dropdownItems = userDropdownMenu.querySelectorAll('.dropdown-item');

userIcon.addEventListener('click', function(e) {
    e.stopPropagation();
    userDropdownMenu.classList.toggle('active');
});

// 드롭다운 메뉴 항목 클릭 시
dropdownItems.forEach(function(item) {
    item.addEventListener('click', function() {
        userDropdownMenu.classList.remove('active');
    });
});

// 다른 곳을 클릭하면 메뉴 닫기
document.addEventListener('click', function(e) {
    if (!e.target.closest('.user-dropdown')) {
        userDropdownMenu.classList.remove('active');
    }
});