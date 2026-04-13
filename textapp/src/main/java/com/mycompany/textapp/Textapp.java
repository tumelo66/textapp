import java.util.Scanner;

/**
 * Main application class for the Registration and Login System
 */
public class Textapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();
        
        System.out.println("=".repeat(50));
        System.out.println("WELCOME TO REGISTRATION & LOGIN SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("\nPlease read the requirements carefully:");
        System.out.println("1. Username: Must contain underscore (_) and be max 5 chars");
        System.out.println("2. Password: Min 8 chars, 1 capital, 1 number, 1 special char");
        System.out.println("3. Cell Phone: Must include +27 country code followed by 9 digits");
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
        
        // REGISTRATION PHASE
        System.out.println("\n" + "=".repeat(50));
        System.out.println("REGISTRATION PHASE");
        System.out.println("=".repeat(50));
        
        // Get first name
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();
        loginSystem.setFirstName(firstName);
        
        // Get last name
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();
        loginSystem.setLastName(lastName);
        
        // Get username with validation
        String username;
        do {
            System.out.print("\nCreate username (must contain _ and be ≤5 chars): ");
            username = scanner.nextLine();
            loginSystem.setUsername(username);
            
            if (!loginSystem.checkUserName(username)) {
                System.out.println(" Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
        } while (!loginSystem.checkUserName(username));
        
        // Get password with validation
        String password;
        do {
            System.out.print("\nCreate password (8+ chars, 1 capital, 1 number, 1 special): ");
            password = scanner.nextLine();
            loginSystem.setPassword(password);
            
            if (!loginSystem.checkPasswordComplexity(password)) {
                System.out.println(" Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
                System.out.println("Example: Password123!");
            }
        } while (!loginSystem.checkPasswordComplexity(password));
        
        // Get cell phone number with validation
        String cellPhone;
        do {
            System.out.print("\nEnter South African cell phone (+27 followed by 9 digits): ");
            cellPhone = scanner.nextLine();
            loginSystem.setCellPhoneNumber(cellPhone);
            
            if (!loginSystem.checkCellPhoneNumber(cellPhone)) {
                System.out.println("❌ Cell phone number incorrectly formatted or does not contain international code.");
                System.out.println("Example: +27123456789");
            }
        } while (!loginSystem.checkCellPhoneNumber(cellPhone));
        
        // Display registration result
        System.out.println("\n" + "=".repeat(50));
        System.out.println(loginSystem.registerUser());
        System.out.println("=".repeat(50));
        
        // LOGIN PHASE
        System.out.println("\n" + "=".repeat(50));
        System.out.println("LOGIN PHASE");
        System.out.println("=".repeat(50));
        
        String loginUsername;
        String loginPassword;
        boolean loginSuccessful = false;
        int attempts = 0;
        int maxAttempts = 3;
        
        while (!loginSuccessful && attempts < maxAttempts) {
            System.out.print("\nEnter username: ");
            loginUsername = scanner.nextLine();
            
            System.out.print("Enter password: ");
            loginPassword = scanner.nextLine();
            
            System.out.println("\n" + loginSystem.returnLoginStatus(loginUsername, loginPassword));
            
            if (loginSystem.loginUser(loginUsername, loginPassword)) {
                loginSuccessful = true;
                System.out.println("\n Login successful! Welcome to the system.");
            } else {
                attempts++;
                if (attempts < maxAttempts) {
                    System.out.println("  Attempts remaining: " + (maxAttempts - attempts));
                }
            }
        }
        
        if (!loginSuccessful) {
            System.out.println("\n Too many failed attempts. Please try again later.");
        }
        
        scanner.close();
    }
}