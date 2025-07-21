function validateForm() {
    const email = document.forms["loginForm"]["email"].value.trim();
    const password = document.forms["loginForm"]["password"].value.trim();

    // Regex: qualunque testo + @ + qualunque dominio + . + estensione
    const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

    if (email === "" || password === "") {
        alert("Tutti i campi devono essere compilati.");
        return false;
    }

    if (!emailRegex.test(email)) {
        alert("Inserisci un'email valida. Es: esempio@gmail.com");
        return false;
    }

    return true;
}