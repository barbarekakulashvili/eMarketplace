function login() {

    const usernameOrEmail =
        document.getElementById("usernameOrEmail").value;

    const password =
        document.getElementById("password").value;

    if(usernameOrEmail.trim() === "" || password.trim() === "") {
        alert("Please input all credentials correctly");
        return;
    }

    fetch("/auth/login", {
        method: "POST",
        headers: {
            "Content-Type":"application/json"
        },
        body: JSON.stringify({
            usernameOrEmail,
            password
        })
    })

    .then(async response => {

        if(!response.ok){

            let errorText = await response.text();

            alert("Please input all credentials correctly");

            return;
        }

        return response.json();
    })

    .then(user => {

        if(!user) return;

        localStorage.setItem("userId", user.id);
        localStorage.setItem("username", user.username);

        location.href = "index.html";
    });
}