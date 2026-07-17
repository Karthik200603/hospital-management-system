window.onload = function () {

    const chartElement = document.getElementById("hospitalChart");

    if (!chartElement) {
        return;
    }

    new Chart(chartElement, {

        type: "bar",

        data: {

            labels: [
                "Patients",
                "Doctors",
                "Appointments",
                "Bills"
            ],

            datasets: [{
                label: "Hospital Statistics",

                data: [
                    patientCount,
                    doctorCount,
                    appointmentCount,
                    billCount
                ],

                backgroundColor: [
                    "#2563EB",
                    "#16A34A",
                    "#F59E0B",
                    "#DC2626"
                ]
            }]
        },

        options: {

            responsive: true,

            plugins: {

                legend: {

                    display: false

                }

            }

        }

    });

};