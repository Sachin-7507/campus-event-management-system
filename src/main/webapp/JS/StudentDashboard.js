let searchByName = (eventname) => {
    let table = document.getElementById("tbl");
    if (!table) return;

    if (eventname.trim() === "") {
        location.href = "showUpcomingEvents"; // reset table to all events
        return;
    }

    let xhttp = new XMLHttpRequest();
    xhttp.onreadystatechange = function () {
        if (this.readyState === 4 && this.status === 200) {
            table.innerHTML = this.responseText;
            history.replaceState(null, '', '?query=' + encodeURIComponent(eventname));
        }
    };

    xhttp.open("GET", "searchEvent?ename=" + encodeURIComponent(eventname), true);
    xhttp.send();
};
