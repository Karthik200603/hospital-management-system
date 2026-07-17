// ===================== GLOBAL =====================

let editingAppointmentId = null;

loadPatients();
loadDoctors();
loadAppointments();

// ===================== SHOW FORM =====================

function showForm() {

    document.getElementById("appointmentForm").style.display = "block";

}

// ===================== LOAD PATIENTS =====================

function loadPatients() {

    fetch("/patients")
        .then(res => res.json())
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

// ===================== LOAD DOCTORS =====================

function loadDoctors() {

    fetch("/doctors")
        .then(res => res.json())
        .then(data => {

            let options = "";

            data.forEach(doctor => {

                options += `
                    <option value="${doctor.doctorId}">
                        ${doctor.doctorName}
                    </option>
                `;

            });

            document.getElementById("doctorSelect").innerHTML = options;

        });

}

// ===================== LOAD APPOINTMENTS =====================

function loadAppointments() {

    fetch("/appointments")
        .then(res => res.json())
        .then(data => {

            displayAppointments(data);

        });

}

// ===================== DISPLAY APPOINTMENTS =====================

function displayAppointments(data) {

    let output = "";

    data.forEach(a => {

        let statusBadge = "";

        if (a.status === "Scheduled") {

            statusBadge =
                `<span class="status scheduled">Scheduled</span>`;

        } else if (a.status === "Completed") {

            statusBadge =
                `<span class="status completed">Completed</span>`;

        } else {

            statusBadge =
                `<span class="status cancelled">Cancelled</span>`;

        }

        output += `

        <tr>

            <td>${a.appointmentId}</td>

            <td>${a.patient.firstName} ${a.patient.lastName}</td>

            <td>${a.doctor.doctorName}</td>

            <td>${a.appointmentDate}</td>

            <td>${a.appointmentTime}</td>

            <td>${statusBadge}</td>

            <td>

                <button onclick="editAppointment(${a.appointmentId})">
                    ✏ Edit
                </button>

                <button onclick="deleteAppointment(${a.appointmentId})">
                    🗑 Delete
                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("appointmentTable").innerHTML = output;

}



// ===================== SEARCH =====================

function searchAppointment() {

    let keyword = document.getElementById("searchKeyword").value;

    if (keyword.trim() === "") {

        loadAppointments();
        return;

    }

    fetch("/appointments/search?keyword=" + encodeURIComponent(keyword))
        .then(res => res.json())
        .then(data => {

            displayAppointments(data);

        });

}

// ===================== EDIT =====================

function editAppointment(id) {

    fetch("/appointments/" + id)
        .then(res => res.json())
        .then(a => {

            editingAppointmentId = id;

            document.getElementById("appointmentForm").style.display = "block";

            document.getElementById("appointmentFormTitle").innerText =
                "✏ Edit Appointment";

            document.getElementById("appointmentSaveBtn").innerText =
                "Update Appointment";

            document.getElementById("patientSelect").value =
                a.patient.patientId;

            document.getElementById("doctorSelect").value =
                a.doctor.doctorId;

            document.getElementById("appointmentDate").value =
                a.appointmentDate;

            document.getElementById("appointmentTime").value =
                a.appointmentTime;

            document.getElementById("status").value =
                a.status;

        });

}

// ===================== SAVE / UPDATE =====================

function saveAppointment() {

    let appointment = {

        patient: {
            patientId: Number(document.getElementById("patientSelect").value)
        },

        doctor: {
            doctorId: Number(document.getElementById("doctorSelect").value)
        },

        appointmentDate: document.getElementById("appointmentDate").value,

        appointmentTime: document.getElementById("appointmentTime").value,

        status: document.getElementById("status").value

    };

    let url = "/appointments";
    let method = "POST";

    if (editingAppointmentId != null) {
        url = "/appointments/" + editingAppointmentId;
        method = "PUT";
    }

    fetch(url, {
        method: method,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(appointment)
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Failed to save appointment");
        }

        return response.json();
    })
    .then(() => {

        alert(editingAppointmentId == null
            ? "Appointment Scheduled Successfully"
            : "Appointment Updated Successfully");

        cancelAppointmentEdit();
        loadAppointments();

    })
    .catch(error => {

        console.error(error);

        alert("Error while saving appointment.");

    });

}

// ===================== DELETE =====================

function deleteAppointment(id) {

    if (!confirm("Delete this appointment?")) {

        return;

    }

    fetch("/appointments/" + id, {

        method: "DELETE"

    })

    .then(() => {

        alert("Appointment Deleted");

        loadAppointments();

    });

}

// ===================== CANCEL =====================

function cancelAppointmentEdit() {

    editingAppointmentId = null;

    document.getElementById("appointmentForm").style.display = "none";

    document.getElementById("appointmentFormTitle").innerText =
        "➕ Schedule Appointment";

    document.getElementById("appointmentSaveBtn").innerText =
        "Save Appointment";

    document.getElementById("patientSelect").selectedIndex = 0;
    document.getElementById("doctorSelect").selectedIndex = 0;
    document.getElementById("appointmentDate").value = "";
    document.getElementById("appointmentTime").value = "";
    document.getElementById("status").selectedIndex = 0;

}