import java.util.Scanner;

public class Registration {

    public String username;
    public String password;
    public String Firstname;
    public String Lastname;
    public String phoneNumber;
    int minLength = 8;

    public Registration() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your first name: ");
        Firstname = scanner.nextLine();

        System.out.println("Enter your last name: ");
        Lastname = scanner.nextLine();

        // Username Validation
        while (true) {
            System.out.print("Please enter username: ");
            username = scanner.nextLine();

            if (isValidUsername(username)) {
                System.out.println("Username has been successfully captured");
                break;
            } else {
                System.out.println("Username is not correctly formatted. Please ensure your username contains an underscore and is more than five characters in length");
            }
        }

        // Password Validation
        while (true) {
            System.out.print("Please enter password: ");
            password = scanner.nextLine();

            if (isValidPassword(password)) {
                System.out.println("Password successfully captured");
                break;
            } else {
                System.out.println("Password is not correctly formatted. Please ensure your password contains at least eight characters, a capital letter, a number, and a special character.");
            }
        }

        // Phone Number Validation
        while (true) {
            System.out.print("Please enter phone number: ");
            phoneNumber = scanner.nextLine();

            if (isValidCellPhoneNumber(phoneNumber)) {
                System.out.println("Cell phone number successfully added");
                break;
            } else {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code");
            }
        }
    }

    public boolean isValidUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    public boolean isValidPassword(String password) {
        if (password == null || password.length() < minLength) {
            return false;
        }
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+={};':|,.<>/?].*");

        return hasUppercase && hasNumber && hasSpecial;
    }

    public boolean isValidCellPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("(\\+27[0-9]{9})|(0[0-9]{9})");
    }
}



