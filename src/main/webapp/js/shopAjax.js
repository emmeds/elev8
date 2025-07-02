document.addEventListener("DOMContentLoaded", function () {
    const buttons = document.querySelectorAll(".category-filter button");
    const container = document.getElementById("product-list");

    buttons.forEach(button => {
        button.addEventListener("click", function (e) {
            e.preventDefault();
            const categoriaId = this.getAttribute("data-categoria");

            if (categoriaId === "all") {
                location.reload(); // Ricarica per tornare allo stato iniziale
                return;
            }

            fetch(`ProdottiPerCategoria?categoriaId=${categoriaId}`)
                .then(response => {
                    if (!response.ok) throw new Error("Errore nella risposta JSON");
                    return response.json();
                })
                .then(prodotti => {
                    container.innerHTML = ""; // Pulisce i vecchi prodotti

                    if (prodotti.length === 0) {
                        container.innerHTML = "<p>Nessun prodotto disponibile per questa categoria.</p>";
                        return;
                    }

                    prodotti.forEach(p => {
                        const card = document.createElement("div");
                        card.className = "product-card";
                        card.innerHTML = `
                            <img src="images/${p.immagine_url}" alt="${p.nome}">
                            <h3>${p.nome}</h3>
                            <p>${p.descrizione}</p>
                            <strong>${p.prezzo} €</strong>
                            <form action="AggiungiAlCarrelloServlet" method="post">
                                <input type="hidden" name="id" value="${p.id}" />
                                <button type="submit" class="btn-carrello">Aggiungi al carrello</button>
                            </form>
                        `;
                        container.appendChild(card);
                    });
                })
                .catch(error => {
                    container.innerHTML = `<p class="error">Errore nel caricamento prodotti: ${error.message}</p>`;
                });
        });
    });
});
