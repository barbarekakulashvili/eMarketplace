const params =
    new URLSearchParams(
        location.search
    );

const id =
    params.get("id");

fetch(`/items/${id}`)
    .then(res => res.json())
    .then(item => {

        document.getElementById("photo").src =
            item.photoUrl;

        document.getElementById("name").innerText =
            item.name;

        document.getElementById("price").innerText =
            "$" + item.price;

        document.getElementById("seller").innerText =
            item.user.username;

        document.getElementById("description").innerText =
            item.description;

        document.getElementById("time").innerText =
            "Posted: " +
            item.submissionTime;
    });