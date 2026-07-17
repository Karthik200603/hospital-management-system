// ===================== GLOBAL =====================

let editingLabTestId = null;

loadPatients();
loadLabTests();

// ===================== LOAD PATIENTS =====================

function loadPatients() {

    fetch("/patients")
        .then(response => response.json())
        .then(data => {

            let options = "";

            data.forEach(patient => {

                options += `

                <option value="${patient.patientId}">
                    ${patient.firstName} ${patient.lastName}
                </option>

                `;

            });

            document.getElementById("patientSelect").innerHTML = options;

        });

}

// ===================== LOAD LAB TESTS =====================

function loadLabTests() {

    fetch("/labtests")
        .then(response => response.json())
        .then(data => {

            displayLabTests(data);

        });

}

// ===================== DISPLAY =====================

function displayLabTests(data) {

    let output = "";

    data.forEach(test => {

        let badge = "";

        if (test.status === "Completed") {

            badge = `<span class="status completed">Completed</span>`;

        } else if (test.status === "Pending") {

            badge = `<span class="status scheduled">Pending</span>`;

        } else {

            badge = `<span class="status cancelled">In Progress</span>`;

        }

        output += `

        <tr>

            <td>${test.labTestId}</td>

            <td>${test.patient.firstName} ${test.patient.lastName}</td>

            <td>${test.testName}</td>

            <td>${test.testDate}</td>

            <td>${test.result}</td>

            <td>${badge}</td>

            <td>

                <button onclick="editLabTest(${test.labTestId})">

                    ✏ Edit

                </button>

                <button onclick="deleteLabTest(${test.labTestId})">

                    🗑 Delete

                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("labTable").innerHTML = output;

}

// ===================== SEARCH =====================

function searchLabTest() {

    let keyword = document.getElementById("searchKeyword").value;

    if (keyword.trim() === "") {

        loadLabTests();

        return;

    }

    fetch("/labtests/search?keyword=" + encodeURIComponent(keyword))
        .then(response => response.json())
        .then(data => {

            displayLabTests(data);

        });

}

// ===================== SHOW FORM =====================

function showForm() {

    document.getElementById("labForm").style.display = "block";

}

// ===================== SAVE / UPDATE =====================

function saveLabTest() {

    let labTest = {

        patient: {

            patientId: document.getElementById("patientSelect").value

        },

        testName: document.getElementById("testName").value,

        testDate: document.getElementById("testDate").value,

        result: document.getElementById("result").value,

        status: document.getElementById("status").value

    };

    let url = "/labtests";

    let method = "POST";

    if (editingLabTestId != null) {

        url = "/labtests/" + editingLabTestId;

        method = "PUT";

    }

    fetch(url, {

        method: method,

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(labTest)

    })

    .then(() => {

        alert(editingLabTestId == null ?

            "Lab Test Added Successfully"

            :

            "Lab Test Updated Successfully");

        cancelLabEdit();

        loadLabTests();

    });

}

// ===================== EDIT =====================

function editLabTest(id) {

    fetch("/labtests/" + id)

        .then(response => response.json())

        .then(test => {

            editingLabTestId = id;

            document.getElementById("labForm").style.display = "block";

            document.getElementById("labFormTitle").innerText =
                "✏ Edit Lab Test";

            document.getElementById("labSaveBtn").innerText =
                "Update Lab Test";

            document.getElementById("patientSelect").value =
                test.patient.patientId;

            document.getElementById("testName").value =
                test.testName;

            document.getElementById("testDate").value =
                test.testDate;

            document.getElementById("result").value =
                test.result;

            document.getElementById("status").value =
                test.status;

        });

}

// ===================== DELETE =====================

function deleteLabTest(id) {

    if (!confirm("Delete this Lab Test?")) {

        return;

    }

    fetch("/labtests/" + id, {

        method: "DELETE"

    })

    .then(() => {

        alert("Lab Test Deleted Successfully");

        loadLabTests();

    });

}

// ===================== CANCEL =====================

function cancelLabEdit() {

    editingLabTestId = null;

    document.getElementById("labForm").style.display = "none";

    document.getElementById("labFormTitle").innerText =
        "➕ Add Lab Test";

    document.getElementById("labSaveBtn").innerText =
        "Save Lab Test";

    document.getElementById("patientSelect").selectedIndex = 0;

    document.getElementById("testName").value = "";

    document.getElementById("testDate").value = "";

    document.getElementById("result").value = "";

    document.getElementById("status").selectedIndex = 0;

}