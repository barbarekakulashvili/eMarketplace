const username =
    localStorage.getItem("username");

document.getElementById("loggedUser")
    .innerText =
    "Logged in as: " + username;

function save() {

    console.log("SAVE CLICKED");

    const file = document.getElementById("photo").files[0];
    const userId = localStorage.getItem("userId");

    if (!userId) {
        alert("You are not logged in");
        return;
    }

    if (!file) {
        alert("Please upload a photo");
        return;
    }

    const formData = new FormData();

    formData.append("name", document.getElementById("name").value);
    formData.append("price", document.getElementById("price").value);
    formData.append("description", document.getElementById("description").value);
    formData.append("photo", file);
    formData.append("userId", userId);

    fetch("/items", {
        method: "POST",
        body: formData
    })
    .then(async res => {
        const text = await res.text();
        console.log("STATUS:", res.status);
        console.log("RESPONSE:", text);

        if (!res.ok) {
            throw new Error(text);
        }

        window.location.replace("index.html");
    })
    .catch(err => {
        console.error("UPLOAD ERROR:", err);
        alert(err.message);
    });
}