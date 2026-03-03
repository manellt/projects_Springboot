// Custom JavaScript for Student Portal

document.addEventListener("DOMContentLoaded", function () {
  // Auto-hide alerts after 5 seconds
  setTimeout(function () {
    const alerts = document.querySelectorAll(".alert");
    alerts.forEach(function (alert) {
      const bsAlert = new bootstrap.Alert(alert);
      bsAlert.close();
    });
  }, 5000);

  // Confirm delete actions
  const deleteLinks = document.querySelectorAll('a[href*="/delete/"]');
  deleteLinks.forEach(function (link) {
    link.addEventListener("click", function (event) {
      if (!confirm("Are you sure you want to delete this item?")) {
        event.preventDefault();
      }
    });
  });
  const toggle = document.getElementById('darkModeToggle');
  toggle.addEventListener('click', () => {
      document.body.classList.toggle('dark-mode');
      localStorage.setItem('darkMode', document.body.classList.contains('dark-mode'));
  });

  // Load saved mode
  if (localStorage.getItem('darkMode') === 'true') {
      document.body.classList.add('dark-mode');
  }
});