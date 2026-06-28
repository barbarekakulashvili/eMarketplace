let page = 0;

window.onload = () => {
    loadItems();
};

function loadItems() {
    const sortElement = document.getElementById("sort");
    const sort = sortElement ? sortElement.value : "dateDesc";

    fetch(`/items?page=${page}&sort=${sort}`)
        .then(res => res.json())
        .then(data => {

            const container = document.getElementById("items");

            container.innerHTML = "";

            data.content.forEach(item => {
                container.innerHTML += `
                    <div class="card" onclick="openItem('${item.id}')">

                        <img src="${item.photoUrl}" />

                        <div class="card-body">
                            <h2>${item.name}</h2>

                            <div class="price">
                                $${item.price}
                            </div>

                            <div class="description">
                                ${item.description || ""}
                            </div>
                        </div>

                    </div>
                `;
            });

            document.getElementById("pageNumber").innerText = page + 1;
        })
        .catch(err => {
            console.error("Failed to load items:", err);
        });
}

function nextPage() {
    page++;
    loadItems();
}

function previousPage() {
    if (page > 0) {
        page--;
        loadItems();
    }
}

function logout() {
    localStorage.removeItem("userId");
    localStorage.removeItem("username");
    location.href = "welcome.html";
}

function openItem(id) {
    window.location.href = `item.html?id=${id}`;
}