document.addEventListener('DOMContentLoaded', function () {
    const menuToggle = document.getElementById('menuToggle');
    const mobileMenu = document.getElementById('mobileMenu');

    if (menuToggle && mobileMenu) {
        const navLinks = mobileMenu.querySelectorAll('.nav-link');

        menuToggle.addEventListener('click', function () {
            menuToggle.classList.toggle('active');
            mobileMenu.classList.toggle('active');
        });

        navLinks.forEach(function (link) {
            link.addEventListener('click', function () {
                menuToggle.classList.remove('active');
                mobileMenu.classList.remove('active');
            });
        });

        window.addEventListener('resize', function () {
            if (window.innerWidth > 768) {
                menuToggle.classList.remove('active');
                mobileMenu.classList.remove('active');
            }
        });
    }

    // ✅ 드롭다운 메뉴 처리
    const userIcon = document.getElementById('userIcon');
    const userDropdownMenu = document.getElementById('userDropdownMenu');

    if (userIcon && userDropdownMenu) {
        const dropdownItems = userDropdownMenu.querySelectorAll('.dropdown-item');

        userIcon.addEventListener('click', function (e) {
            e.stopPropagation();
            userDropdownMenu.classList.toggle('active');
        });

        dropdownItems.forEach(function (item) {
            item.addEventListener('click', function () {
                userDropdownMenu.classList.remove('active');
            });
        });

        document.addEventListener('click', function (e) {
            if (!e.target.closest('.user-dropdown')) {
                userDropdownMenu.classList.remove('active');
            }
        });
    }
});
