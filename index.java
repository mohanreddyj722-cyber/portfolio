// Welcome Message
window.onload = function () {
    alert("Welcome to Alex Carter's Portfolio!");
};

// Hire Me Button
function showMessage() {
    alert("Thank you for visiting my portfolio. I look forward to connecting with you!");
}

// Dark Mode Toggle
function toggleTheme() {
    document.body.classList.toggle("dark-mode");
}

// Scroll to Contact Section
function contactMe() {
    document.getElementById("contact").scrollIntoView({
        behavior: "smooth"
    });
}

// Show Current Year in Footer
document.addEventListener("DOMContentLoaded", function () {
    const year = document.getElementById("year");
    if (year) {
        year.textContent = new Date().getFullYear();
    }
});

// Scroll Animation
const sections = document.querySelectorAll("section");

window.addEventListener("scroll", () => {
    sections.forEach(section => {
        const position = section.getBoundingClientRect().top;

        if (position < window.innerHeight - 100) {
            section.style.opacity = "1";
            section.style.transform = "translateY(0)";
        }
    });
});
