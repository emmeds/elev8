document.addEventListener("DOMContentLoaded", function () {
    const emailInput = document.getElementById("email");
    const emailFeedback = document.createElement("div");
    emailInput.parentNode.insertBefore(emailFeedback, emailInput.nextSibling);

    let timeout = null;

    emailInput.addEventListener("input", function () {
        clearTimeout(timeout);
        const email = emailInput.value;

        if (!email.includes("@")) {
            emailFeedback.textContent = "Inserisci un'email valida.";
            emailFeedback.style.color = "gray";
            return;
        }

        timeout = setTimeout(() => {
            fetch(`VerificaEmail?email=${encodeURIComponent(email)}`)
                .then(r => r.json())
                .then(data => {
                    if (data.disponibile) {
                        emailFeedback.textContent = "Email disponibile ✅";
                        emailFeedback.style.color = "green";
                    } else {
                        emailFeedback.textContent = "Email già registrata ❌";
                        emailFeedback.style.color = "red";
                    }
                })
                .catch(() => {
                    emailFeedback.textContent = "Errore nella verifica.";
                    emailFeedback.style.color = "orange";
                });
        }, 300); // debounce per evitare troppe richieste
    });
});
