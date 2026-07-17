// ===================== LOAD PATIENTS =====================

let editingPatientId = null;

loadPatients();

// ===================== LOAD PATIENTS =====================

function loadPatients() {

    fetch("/patients")
        .then(response => response.json())
        .then(data => {

            displayPatients(data);

        });

}

// ===================== DISPLAY PATIENTS =====================

function displayPatients(data) {

    let output = "";

    data.forEach(patient => {

        output += `

        <tr>

            <td>${patient.patientId}</td>

            <td>${patient.firstName} ${patient.lastName}</td>

            <td>${patient.age}</td>

            <td>${patient.disease}</td>

            <td>

                <button onclick="editPatient(${patient.patientId})">
                    ✏ Edit
                </button>

                <button onclick="deletePatient(${patient.patientId})">
                    🗑 Delete
                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("patientTable").innerHTML = output;

}

// ===================== SEARCH PATIENT =====================

function searchPatient() {

    let keyword = document.getElementById("searchKeyword").value;

    if (keyword.trim() === "") {

        loadPatients();
        return;

    }

    fetch("/patients/search?keyword=" + encodeURIComponent(keyword))
        .then(response => response.json())
        .then(data => {

            displayPatients(data);

        });

}

// ===================== SHOW FORM =====================

function showForm() {

    document.getElementById("patientForm").style.display = "block";

}

// ===================== EDIT PATIENT =====================

function editPatient(id) {

    fetch("/patients/" + id)
        .then(response => response.json())
        .then(patient => {

            editingPatientId = id;

            document.getElementById("patientForm").style.display = "block";

            document.getElementById("patientFormTitle").innerText = "✏ Edit Patient";

            document.getElementById("patientSaveBtn").innerText = "Update Patient";

            document.getElementById("firstName").value = patient.firstName;
            document.getElementById("lastName").value = patient.lastName;
            document.getElementById("age").value = patient.age;
            document.getElementById("gender").value = patient.gender;
            document.getElementById("phone").value = patient.phone;
            document.getElementById("email").value = patient.email;
            document.getElementById("address").value = patient.address;
            document.getElementById("bloodGroup").value = patient.bloodGroup;
            document.getElementById("disease").value = patient.disease;

        });

}

// ===================== SAVE / UPDATE PATIENT =====================

function savePatient() {

    let patient = {

        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        age: document.getElementById("age").value,
        gender: document.getElementById("gender").value,
        phone: document.getElementById("phone").value,
        email: document.getElementById("email").value,
        address: document.getElementById("address").value,
        bloodGroup: document.getElementById("bloodGroup").value,
        disease: document.getElementById("disease").value

    };

    let url = "/patients";
    let method = "POST";

    if (editingPatientId != null) {

        url = "/patients/" + editingPatientId;
        method = "PUT";

    }

    fetch(url, {

        method: method,

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(patient)

    })

    .then(() => {

        if (editingPatientId == null) {

            alert("Patient Added Successfully");

        } else {

            alert("Patient Updated Successfully");

        }

        cancelPatientEdit();

        loadPatients();

    });

}

// ===================== DELETE PATIENT =====================

function deletePatient(id) {

    if (!confirm("Are you sure you want to delete this patient?")) {

        return;

    }

    fetch("/patients/" + id, {

        method: "DELETE"

    })

    .then(() => {

        alert("Patient Deleted Successfully");

        loadPatients();

    });

}

// ===================== CANCEL EDIT =====================

function cancelPatientEdit() {

    editingPatientId = null;

    document.getElementById("patientForm").style.display = "none";

    document.getElementById("patientFormTitle").innerText = "➕ Add Patient";

    document.getElementById("patientSaveBtn").innerText = "Save Patient";

    document.getElementById("firstName").value = "";
    document.getElementById("lastName").value = "";
    document.getElementById("age").value = "";
    document.getElementById("gender").value = "";
    document.getElementById("phone").value = "";
    document.getElementById("email").value = "";
    document.getElementById("address").value = "";
    document.getElementById("bloodGroup").value = "";
    document.getElementById("disease").value = "";

}