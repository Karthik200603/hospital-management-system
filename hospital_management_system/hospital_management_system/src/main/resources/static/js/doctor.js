// ================= LOAD DOCTORS =================

let editingDoctorId = null;

loadDoctors();

function loadDoctors() {

    fetch("/doctors")
        .then(res => res.json())
        .then(data => {

            displayDoctors(data);

        });

}

// ================= DISPLAY DOCTORS =================

function displayDoctors(data) {

    let output = "";

    data.forEach(doctor => {

        output += `

        <tr>

            <td>${doctor.doctorId}</td>

            <td>${doctor.doctorName}</td>

            <td>${doctor.specialization}</td>

            <td>${doctor.experience}</td>

            <td>₹${doctor.consultationFee}</td>

            <td>

                <button onclick="editDoctor(${doctor.doctorId})">
                    ✏ Edit
                </button>

                <button onclick="deleteDoctor(${doctor.doctorId})">
                    🗑 Delete
                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("doctorTable").innerHTML = output;

}

// ================= SEARCH DOCTOR =================

function searchDoctor() {

    let keyword = document.getElementById("searchKeyword").value;

    if (keyword.trim() === "") {

        loadDoctors();
        return;

    }

    fetch("/doctors/search?keyword=" + encodeURIComponent(keyword))
        .then(res => res.json())
        .then(data => {

            displayDoctors(data);

        });

}

// ================= SHOW FORM =================

function showForm() {

    document.getElementById("doctorForm").style.display = "block";

}

// ================= EDIT DOCTOR =================

function editDoctor(id) {

    fetch("/doctors/" + id)
        .then(res => res.json())
        .then(doctor => {

            editingDoctorId = id;

            document.getElementById("doctorForm").style.display = "block";

            document.getElementById("doctorName").value = doctor.doctorName;
            document.getElementById("specialization").value = doctor.specialization;
            document.getElementById("phone").value = doctor.phone;
            document.getElementById("email").value = doctor.email;
            document.getElementById("experience").value = doctor.experience;
            document.getElementById("consultationFee").value = doctor.consultationFee;

            document.querySelector("#doctorForm button").innerText = "Update";

        });

}

// ================= SAVE / UPDATE DOCTOR =================

function saveDoctor() {

    let doctor = {

        doctorName: document.getElementById("doctorName").value,
        specialization: document.getElementById("specialization").value,
        phone: document.getElementById("phone").value,
        email: document.getElementById("email").value,
        experience: document.getElementById("experience").value,
        consultationFee: document.getElementById("consultationFee").value

    };

    let url = "/doctors";
    let method = "POST";

    if (editingDoctorId != null) {

        url = "/doctors/" + editingDoctorId;
        method = "PUT";

    }

    fetch(url, {

        method: method,

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(doctor)

    })

    .then(() => {

        if (editingDoctorId == null) {

            alert("Doctor Added Successfully");

        } else {

            alert("Doctor Updated Successfully");

        }

        editingDoctorId = null;

        document.querySelector("#doctorForm button").innerText = "Save";

        document.getElementById("doctorForm").reset?.();

        document.getElementById("doctorName").value = "";
        document.getElementById("specialization").value = "";
        document.getElementById("phone").value = "";
        document.getElementById("email").value = "";
        document.getElementById("experience").value = "";
        document.getElementById("consultationFee").value = "";

        document.getElementById("doctorForm").style.display = "none";

        loadDoctors();

    });

}

// ================= DELETE DOCTOR =================

function deleteDoctor(id) {

    if (!confirm("Are you sure you want to delete this doctor?")) {

        return;

    }

    fetch("/doctors/" + id, {

        method: "DELETE"

    })

    .then(() => {

        alert("Doctor Deleted Successfully");

        loadDoctors();

    });

}