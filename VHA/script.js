let symptoms = []; 
let allAvailableSymptoms = []; 

document.addEventListener("DOMContentLoaded", () => {
    fetch("http://localhost:8000/symptoms")
        .then(res => res.json())
        .then(data => {
            allAvailableSymptoms = data;
            renderAvailableSymptoms(); 
        })
        .catch(err => console.error("Error loading symptoms:", err));
});

function renderAvailableSymptoms() {
    let container = document.getElementById("availableSymptoms");
    container.innerHTML = ""; 

    let unselectedSymptoms = allAvailableSymptoms.filter(symp => !symptoms.includes(symp));

    unselectedSymptoms.forEach(symp => {
        let chip = document.createElement("span");
        chip.className = "avail-symptom-chip";
        chip.innerText = symp;
        
        chip.onclick = () => {
            let input = document.getElementById("symptom");
            input.value = symp;
            addSymptom();
        };
        container.appendChild(chip);
    });
}

function handleEnter(event) {
    if (event.key === "Enter") addSymptom();
}

function addSymptom() {
    let input = document.getElementById("symptom");
    let value = input.value.trim().toLowerCase();

    if (value === "" || symptoms.includes(value)) {
        input.value = "";
        return;
    }

    symptoms.push(value);
    renderSymptoms();         
    renderAvailableSymptoms(); 
    
    input.value = "";
    input.focus();
}

function removeSymptom(symptom) {
    symptoms = symptoms.filter(s => s !== symptom);
    renderSymptoms();         
    renderAvailableSymptoms(); 
}

function renderSymptoms() {
    let listContainer = document.getElementById("symptomList");
    listContainer.innerHTML = "";

    symptoms.forEach(symptom => {
        let tag = document.createElement("div");
        tag.className = "symptom-tag";
        tag.innerHTML = `${symptom} <span class="remove-tag" onclick="removeSymptom('${symptom}')">×</span>`;
        listContainer.appendChild(tag);
    });
}

function diagnose() {
    let patientId = document.getElementById("patientId").value.trim();
    let patientAge = document.getElementById("patientAge").value.trim();
    let patientGender = document.getElementById("patientGender").value;

    // 1. Check if fields are empty
    if (!patientId || !patientAge || !patientGender) {
        alert("Please fill in the Patient ID, Age, and Gender.");
        return;
    }

    // 2. NEW: Verify Patient ID format (Must be "P-" followed by numbers)
    let idPattern = /^P-\d+$/;
    if (!idPattern.test(patientId)) {
        alert("Patient ID must be in the format P-XXX (e.g., P-101, P-205).");
        return;
    }

    // 3. NEW: Verify Age is greater than 0
    let ageNumber = parseInt(patientAge, 10);
    if (isNaN(ageNumber) || ageNumber <= 0) {
        alert("Age must be a valid number greater than 0.");
        return;
    }

    // 4. Check if symptoms are empty
    if (symptoms.length === 0) {
        alert("Please enter at least one symptom.");
        return;
    }

    let resultsArea = document.getElementById("resultsArea");
    resultsArea.innerHTML = "<p style='text-align:center;'>Analyzing symptoms...</p>";

    let payload = `${patientId}|${patientAge}|${patientGender}|${symptoms.join(",")}`;

    fetch("http://localhost:8000/diagnose", {
        method: "POST",
        body: payload
    })
    .then(res => res.json())
    .then(data => {
        resultsArea.innerHTML = "";

        if (data.length === 0) {
            resultsArea.innerHTML = `<div class="container" style="text-align:center;"><p>No highly probable matches found.</p></div>`;
            return;
        }

        data.forEach(item => {
            let card = document.createElement("div");
            card.className = "card";
            let color = item.probability > 70 ? "#ef4444" : (item.probability > 40 ? "#f59e0b" : "#3b82f6");
            card.style.borderLeftColor = color;

            card.innerHTML = `
                <div class="card-header">
                    <h3 class="disease-name">${item.diseaseName}</h3>
                    <div class="probability-badge" style="color: ${color}; background: ${color}1A;">${item.probability}% Match</div>
                </div>
                <div class="progress-bar-bg"><div class="progress-bar-fill" style="width: ${item.probability}%; background-color: ${color};"></div></div>
                <div class="cure-section"><span class="cure-label">💊 Recommended Action:</span>${item.cure}</div>
            `;
            resultsArea.appendChild(card);
        });
    })
    .catch(error => {
        console.error("Error:", error);
        resultsArea.innerHTML = "<p style='text-align:center; color:red;'>Error connecting to engine.</p>";
    });
}

function goToReport() {
    window.location.href = "/report.html";
}