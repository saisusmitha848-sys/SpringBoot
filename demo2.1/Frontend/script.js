
let students = [];

function getStudents() {

    let message = document.getElementById("message");

    message.innerHTML = "Loading student details...";

    fetch("http://localhost:1010/getstud")
    .then(response => {

        if (!response.ok) {
            throw new Error("API Error");
        }

        return response.json();
    })
    .then(data => {

        students = data;

        displayStudents(students);
        updateDashboard(students);

        message.innerHTML = "Student details loaded successfully!";

    })
    .catch(error => {

        message.innerHTML = "Unable to load student details.";
        console.log(error);

    });
}


// Display students

function displayStudents(list) {

    let table = document.getElementById("studentTable");

    table.innerHTML = "";

    if (list.length === 0) {
        table.innerHTML =
            "<tr><td colspan='4'>No students found</td></tr>";
        return;
    }

    list.forEach(student => {

        let row = `
            <tr>
                <td>${student.id}</td>
                <td>👤 ${student.name}</td>
                <td>${student.department}</td>
                <td>${student.age} Years</td>
            </tr>
        `;

        table.innerHTML += row;

    });

}


// Dashboard calculations

function updateDashboard(data) {

    document.getElementById("total").innerHTML = data.length;

    let departments = new Set(
        data.map(student => student.department)
    );

    document.getElementById("departments").innerHTML =
        departments.size;

    let totalAge = data.reduce(
        (sum, student) => sum + Number(student.age), 0
    );

    let average = data.length
        ? (totalAge / data.length).toFixed(1)
        : 0;

    document.getElementById("average").innerHTML = average;
}


// Search students

function searchStudents() {

    let value = document.getElementById("search")
        .value.toLowerCase();

    let result = students.filter(student =>
        String(student.name).toLowerCase().includes(value) ||
        String(student.department).toLowerCase().includes(value) ||
        String(student.id).includes(value)
    );

    displayStudents(result);

}
