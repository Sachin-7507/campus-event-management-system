// Hide all main sections
function hideAll() {
    document.querySelectorAll(".section").forEach(sec => sec.style.display = "none");
}

// Show main dashboard
function showDashboard() {
    hideAll();
    document.getElementById("dashboardSection").style.display = "block";
}

// Show event section
function showEvents() {
    hideAll();
    document.getElementById("eventSection").style.display = "block";
    document.getElementById("viewEventSection").style.display = "none";
   
}

// Show student section (FIXED)
function showStudents() {
    hideAll();
    document.getElementById("studentSection").style.display = "block";
    document.getElementById("viewStudentSection").style.display = "none"; // ✅ hide table
}


// Show View Event table
function showViewEventTable() {
    showEvents();
    document.getElementById("viewEventSection").style.display = "block";
}
