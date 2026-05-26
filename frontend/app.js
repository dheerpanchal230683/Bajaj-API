document.addEventListener("DOMContentLoaded", () => {
    // Elements
    const jsonInput = document.getElementById("json-input");
    const formatBtn = document.getElementById("format-json-btn");
    const jsonError = document.getElementById("json-error");
    const errorMessage = document.getElementById("error-message");
    const apiUrlInput = document.getElementById("api-url-input");
    const resetApiUrlBtn = document.getElementById("reset-api-url");
    const submitBtn = document.getElementById("submit-btn");
    const submitSpinner = document.getElementById("submit-spinner");
    
    const responseCard = document.getElementById("response-card");
    const statusBadge = document.getElementById("status-badge");
    const resUserId = document.getElementById("res-user-id");
    const resEmail = document.getElementById("res-email");
    const resRoll = document.getElementById("res-roll");
    
    const resSum = document.getElementById("res-sum");
    const resAlternating = document.getElementById("res-alternating");
    
    const filterChipsContainer = document.getElementById("filter-chips-container");
    const rawJsonToggle = document.getElementById("raw-json-toggle");
    const rawJsonContent = document.getElementById("raw-json-content");
    const rawJsonOutput = document.getElementById("raw-json-output");

    // Local state for response data
    let apiResponse = null;

    // Reset API URL helper
    resetApiUrlBtn.addEventListener("click", () => {
        // If hosted on Render, we'll replace this with the hosted URL.
        apiUrlInput.value = "http://localhost:8080/bfhl";
    });

    // Format JSON input beautifully
    formatBtn.addEventListener("click", () => {
        try {
            const rawVal = jsonInput.value.trim();
            if (!rawVal) return;
            const parsed = JSON.parse(rawVal);
            jsonInput.value = JSON.stringify(parsed, null, 2);
            jsonError.classList.add("hidden");
        } catch (e) {
            showError("Cannot format: Invalid JSON format");
        }
    });

    // Error helper
    function showError(msg) {
        errorMessage.textContent = msg;
        jsonError.classList.remove("hidden");
        jsonError.scrollIntoView({ behavior: "smooth", block: "nearest" });
    }

    // Toggle Raw JSON Accordion
    rawJsonToggle.addEventListener("click", () => {
        rawJsonToggle.classList.toggle("active");
        rawJsonContent.classList.toggle("hidden");
    });

    // Handle interactive filtering
    filterChipsContainer.addEventListener("click", (e) => {
        const chip = e.target.closest(".chip");
        if (!chip) return;

        chip.classList.toggle("active");
        const filterType = chip.getAttribute("data-filter");
        const listDisplayBox = document.getElementById(`box-${filterType}`);

        if (chip.classList.contains("active")) {
            listDisplayBox.classList.remove("hidden");
        } else {
            listDisplayBox.classList.add("hidden");
        }
    });

    // Submit handler
    submitBtn.addEventListener("click", async () => {
        // Reset state
        jsonError.classList.add("hidden");
        
        const rawJsonText = jsonInput.value.trim();
        if (!rawJsonText) {
            showError("Please enter some input JSON data.");
            return;
        }

        // Validate JSON structure
        let payload;
        try {
            payload = JSON.parse(rawJsonText);
        } catch (e) {
            showError("Invalid JSON structure: " + e.message);
            return;
        }

        if (!payload || typeof payload !== "object") {
            showError("JSON must be a valid object (e.g. { 'data': [...] })");
            return;
        }

        if (!payload.data || !Array.isArray(payload.data)) {
            showError("JSON must contain a 'data' array field. Example: { 'data': ['A', '1'] }");
            return;
        }

        // UI Loading state
        submitBtn.disabled = true;
        submitSpinner.classList.remove("hidden");
        document.querySelector(".btn-text").textContent = "Processing...";

        const apiUrl = apiUrlInput.value.trim();

        try {
            const response = await fetch(apiUrl, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                const errData = await response.json().catch(() => ({}));
                throw new Error(errData.message || `Server responded with status ${response.status}`);
            }

            apiResponse = await response.json();
            renderResponse(apiResponse);

        } catch (err) {
            console.error(err);
            statusBadge.className = "response-status-badge failed";
            statusBadge.innerHTML = `<i class="fa-solid fa-circle-xmark"></i> <span>Failed</span>`;
            showError("API Request Failed: " + err.message);
            
            // Still show raw response section if there's any response
            responseCard.classList.remove("hidden");
        } finally {
            submitBtn.disabled = false;
            submitSpinner.classList.add("hidden");
            document.querySelector(".btn-text").textContent = "Process Array";
        }
    });

    // Render response into UI
    function renderResponse(res) {
        // Status badge
        statusBadge.className = "response-status-badge success";
        statusBadge.innerHTML = `<i class="fa-solid fa-circle-check"></i> <span>Success 200 OK</span>`;

        // User Metadata
        resUserId.textContent = res.user_id || "-";
        resEmail.textContent = res.email || "-";
        resRoll.textContent = res.roll_number || "-";

        // Metrics
        resSum.textContent = res.sum_of_numbers !== undefined ? res.sum_of_numbers : "0";
        resAlternating.textContent = res.alternating_caps_reverse || "-";

        // Category Lists
        renderList("evenNumbers", res.even_numbers || []);
        renderList("oddNumbers", res.odd_numbers || []);
        renderList("alphabets", res.alphabets || []);
        renderList("specialCharacters", res.special_characters || []);

        // Raw Response Output
        rawJsonOutput.textContent = JSON.stringify(res, null, 2);

        // Show Response Card
        responseCard.classList.remove("hidden");
        responseCard.scrollIntoView({ behavior: "smooth" });
    }

    // Helper to render individual item tags in a box
    function renderList(type, list) {
        const container = document.getElementById(`items-${type}`);
        container.innerHTML = "";
        
        list.forEach(item => {
            const tag = document.createElement("span");
            tag.className = "item-tag";
            tag.textContent = item;
            container.appendChild(tag);
        });

        // Ensure display matches the current filter active status
        const chip = document.querySelector(`.chip[data-filter="${type}"]`);
        const box = document.getElementById(`box-${type}`);
        if (chip.classList.contains("active")) {
            box.classList.remove("hidden");
        } else {
            box.classList.add("hidden");
        }
    }
});
