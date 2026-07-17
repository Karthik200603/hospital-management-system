loadPatients();
loadBills();

function showForm(){

document.getElementById("billForm").style.display="block";

}

function loadPatients(){

fetch("/patients")
.then(res=>res.json())
.then(data=>{

let output="";

data.forEach(patient=>{

output+=`
<option value="${patient.patientId}">
${patient.firstName} ${patient.lastName}
</option>
`;

});

document.getElementById("patientSelect").innerHTML=output;

});

}

function loadBills(){

fetch("/bills")
.then(res=>res.json())
.then(data=>{

let output="";

data.forEach(bill=>{

output+=`

<tr>

<td>${bill.billId}</td>

<td>${bill.patient.firstName}</td>

<td>₹${bill.amount}</td>

<td>${bill.paymentMethod}</td>

<td>${bill.paymentStatus}</td>

<td>${bill.billDate}</td>

</tr>

`;

});

document.getElementById("billTable").innerHTML=output;

});

}

function saveBill(){

let bill={

patient:{
patientId:document.getElementById("patientSelect").value
},

amount:document.getElementById("amount").value,

paymentMethod:document.getElementById("paymentMethod").value,

paymentStatus:document.getElementById("paymentStatus").value,

billDate:document.getElementById("billDate").value

};

fetch("/bills",{

method:"POST",

headers:{
"Content-Type":"application/json"
},

body:JSON.stringify(bill)

})
.then(()=>{

alert("Bill Generated Successfully");

location.reload();

});

}