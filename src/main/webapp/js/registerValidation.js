function validateForm() {
    const email = document.forms["registerForm"]["email"].value.trim();
    const password = document.forms["registerForm"]["password"].value;
    const confirmPassword = document.forms["registerForm"]["confirmPassword"].value;

    const strongPasswordRegex = /^(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-={}[\]:;"'<>,.?/\\|~`]).{6,}$/;
    const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

    if (!emailRegex.test(email)) {
        alert("Inserisci un'email valida (es: nome@email.com).");
        return false;
    }

    if (password !== confirmPassword) {
        alert("Le password non coincidono.");
        return false;
    }

    if (!strongPasswordRegex.test(password)) {
        alert("La password deve contenere almeno 6 caratteri, una lettera maiuscola, un numero e un carattere speciale.");
        return false;
    }

    return true;
}