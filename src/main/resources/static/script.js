async function analyzeResume() {

    const file =
        document.getElementById("resumeFile")
                .files[0];

    const result =
        document.getElementById("result");

    const loading =
        document.getElementById("loading");

    result.innerHTML = "";

    if (!file) {

        result.innerHTML =
            "<p class='error'>Please choose a PDF.</p>";

        return;
    }

    const formData = new FormData();

    formData.append("file", file);

    loading.style.display = "block";

    try {

        const response = await fetch(
            "/resume/analyze",
            {
                method: "POST",
                body: formData
            }
        );

        if (!response.ok) {

            throw new Error(await response.text());

        }

        // const data = await response.json();
        if (!response.ok) {

    const error = await response.text();

    alert(error);

    return;
}

const data = await response.json();

        loading.style.display = "none";

        result.innerHTML = `

<div class="success">
✅ Analysis Completed Successfully
</div>

<div class="section">

<h2>💻 Skills Found</h2>

<ul>

${data.skillsFound.map(skill => `<li>${skill}</li>`).join("")}

</ul>

</div>

<div class="section">

<h2>⚠ Missing Skills</h2>

<ul>

${data.missingSkills.map(skill => `<li>${skill}</li>`).join("")}

</ul>

</div>

<div class="section">

<h2>💡 Suggestions</h2>

<ul>

${data.suggestions.map(s => `<li>${s}</li>`).join("")}

</ul>

</div>

`;

    }

    catch (error) {

        loading.style.display = "none";

        result.innerHTML =

            `<p class="error">${error.message}</p>`;

    }

}