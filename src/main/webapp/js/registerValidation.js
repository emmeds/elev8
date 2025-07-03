function validateForm() {
    const password = document.forms["registerForm"]["password"].value;
    const confirmPassword = document.forms["registerForm"]["confirmPassword"].value;

    const strongPasswordRegex = /^(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-={}[\]:;"'<>,.?/\\|~`]).{6,}$/;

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