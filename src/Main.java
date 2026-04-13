import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        // Step 1: Registration
        System.out.println(" Registration ");
        Registration reg = new Registration();
        System.out.println("Registration completed successfully!");

        // Step 2: Login
        System.out.println("Login ");
        Login login = new Login(reg.username, reg.password, reg.Firstname, reg.Lastname);
        login.LoginUser();

    }
}