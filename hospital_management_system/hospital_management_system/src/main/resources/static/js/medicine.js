// ===================== GLOBAL =====================

let editingMedicineId = null;

loadMedicines();

// ===================== LOAD MEDICINES =====================

function loadMedicines() {

    fetch("/medicines")
        .then(response => response.json())
        .then(data => {

            displayMedicines(data);

        });

}

// ===================== DISPLAY =====================

function displayMedicines(data) {

    let output = "";

    data.forEach(medicine => {

        output += `

        <tr>

            <td>${medicine.medicineId}</td>

            <td>${medicine.medicineName}</td>

            <td>${medicine.category}</td>

            <td>${medicine.manufacturer}</td>

            <td>₹${medicine.price}</td>

            <td>${medicine.stock}</td>

            <td>${medicine.expiryDate}</td>

            <td>

                <button onclick="editMedicine(${medicine.medicineId})">

                    ✏ Edit

                </button>

                <button onclick="deleteMedicine(${medicine.medicineId})">

                    🗑 Delete

                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("medicineTable").innerHTML = output;

}

// ===================== SEARCH =====================

function searchMedicine() {

    let keyword = document.getElementById("searchKeyword").value;

    if (keyword.trim() === "") {

        loadMedicines();

        return;

    }

    fetch("/medicines/search?keyword=" + encodeURIComponent(keyword))
        .then(response => response.json())
        .then(data => {

            displayMedicines(data);

        });

}

// ===================== SHOW FORM =====================

function showForm() {

    document.getElementById("medicineForm").style.display = "block";

}

// ===================== SAVE / UPDATE =====================

function saveMedicine() {

    let medicine = {

        medicineName: document.getElementById("medicineName").value,

        category: document.getElementById("category").value,

        manufacturer: document.getElementById("manufacturer").value,

        price: document.getElementById("price").value,

        stock: document.getElementById("stock").value,

        expiryDate: document.getElementById("expiryDate").value

    };

    let url = "/medicines";

    let method = "POST";

    if (editingMedicineId != null) {

        url = "/medicines/" + editingMedicineId;

        method = "PUT";

    }

    fetch(url, {

        method: method,

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(medicine)

    })

    .then(response => {

        if (!response.ok) {

            throw new Error("Unable to save medicine.");

        }

        return response.json();

    })

    .then(() => {

        alert(editingMedicineId == null
            ? "Medicine Added Successfully"
            : "Medicine Updated Successfully");

        cancelMedicineEdit();

        loadMedicines();

    })

    .catch(error => {

        alert(error.message);

    });

}

// ===================== EDIT =====================

function editMedicine(id) {

    fetch("/medicines/" + id)

        .then(response => response.json())

        .then(medicine => {

            editingMedicineId = id;

            document.getElementById("medicineForm").style.display = "block";

            document.getElementById("medicineFormTitle").innerText =
                "✏ Edit Medicine";

            document.getElementById("medicineSaveBtn").innerText =
                "Update Medicine";

            document.getElementById("medicineName").value =
                medicine.medicineName;

            document.getElementById("category").value =
                medicine.category;

            document.getElementById("manufacturer").value =
                medicine.manufacturer;

            document.getElementById("price").value =
                medicine.price;

            document.getElementById("stock").value =
                medicine.stock;

            document.getElementById("expiryDate").value =
                medicine.expiryDate;

        });

}

// ===================== DELETE =====================

function deleteMedicine(id) {

    if (!confirm("Delete this medicine?")) {

        return;

    }

    fetch("/medicines/" + id, {

        method: "DELETE"

    })

    .then(() => {

        alert("Medicine Deleted Successfully");

        loadMedicines();

    });

}

// ===================== CANCEL =====================

function cancelMedicineEdit() {

    editingMedicineId = null;

    document.getElementById("medicineForm").style.display = "none";

    document.getElementById("medicineFormTitle").innerText =
        "➕ Add Medicine";

    document.getElementById("medicineSaveBtn").innerText =
        "Save Medicine";

    document.getElementById("medicineName").value = "";

    document.getElementById("category").value = "";

    document.getElementById("manufacturer").value = "";

    document.getElementById("price").value = "";

    document.getElementById("stock").value = "";

    document.getElementById("expiryDate").value = "";

}