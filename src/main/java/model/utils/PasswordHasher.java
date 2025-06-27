package model.utils;

public class PasswordHasher {

        public static void main(String[] args) {
            String passwordInChiaro = "Manuel2004!";
            String hash = PasswordUtils.encryptPassword(passwordInChiaro);
            System.out.println("Password hashata: " + hash);
        }
}
