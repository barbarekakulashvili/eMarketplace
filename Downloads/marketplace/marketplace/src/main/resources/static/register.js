function register() {

    const username = document.getElementById("username").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const birthday = document.getElementById("birthday").value;

    if (
        username.trim() === "" ||
        email.trim() === "" ||
        password.trim() === "" ||
        birthday.trim() === ""
    ) {
        alert("Please fill in all fields correctly");
        return;
    }

    fetch("/auth/register", {

        method: "POST",
        headers: {
            "Content-Type":"application/json"
        },
        body: JSON.stringify({
            username,
            email,
            password,
            birthday
        })
    })

    .then(async response => {

        const text = await response.text();

        if(response.ok){
            alert("Registration successful");
            location.href = "login.html";
        }
        else {
            alert("Registration failed: " + text);
        }
    })
    .catch(() => {
        alert("Server error. Try again later.");
    });
}