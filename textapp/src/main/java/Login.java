import java.util.regex.Pattern;
import java.util.Scanner;

/**
 * Login class handles user registration and authentication
 * Reference for regex: https://regexr.com/ for cell phone number validation
 */
public class Login {
    // User data storage
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    
    // Registration status messages
    private String usernameMessage;
    private String passwordMessage;
    private String cellPhoneMessage;
    
    // Constructor
    public Login() {
        this.username = "";
        this.password = "";
        this.cellPhoneNumber = "";
        this.firstName = "";
        this.lastName = "";
    }
    
    /**
     * Checks if username contains an underscore and is no more than 5 characters
     * @param username The username to validate
     * @return true if valid, false otherwise
     */
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Checks password complexity:
     * - At least 8 characters long
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     * @param password The password to validate
     * @return true if valid, false otherwise
     */
    public boolean checkPasswordComplexity(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasCapital = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = !password.matches("[A-Za-z0-9]*");
        
        return hasMinLength && hasCapital && hasNumber && hasSpecial;
    }
    
    /**
     * Validates South African cell phone number with international code
     * Reference: Regex pattern inspired by international phone number validation
     * Pattern matches: +27 followed by 9 digits (total 12 characters including +)
     * @param phoneNumber The cell phone number to validate
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber(String phoneNumber) {
        // Regex explanation:
        // ^ - start of string
        // \\+ - literal plus sign
        // 27 - South Africa country code
        // [0-9]{9}$ - exactly 9 digits at the end
        String regex = "^\\+27[0-9]{9}$";
        return Pattern.matches(regex, phoneNumber);
    }
    
    /**
     * Returns registration messages based on validation results
     * @return Combined registration status message
     */
    public String registerUser() {
        StringBuilder result = new StringBuilder();
        
        // Check username
        if (!checkUserName(username)) {
            usernameMessage = "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
            result.append(usernameMessage).append("\n");
        } else {
            usernameMessage = "Username successfully captured.";
            result.append(usernameMessage).append("\n");
        }
        
        // Check password
        if (!checkPasswordComplexity(password)) {
            passwordMessage = "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
            result.append(passwordMessage).append("\n");
        } else {
            passwordMessage = "Password successfully captured.";
            result.append(passwordMessage).append("\n");
        }
        
        // Check cell phone
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            cellPhoneMessage = "Cell phone number incorrectly formatted or does not contain international code.";
            result.append(cellPhoneMessage).append("\n");
        } else {
            cellPhoneMessage = "Cell phone number successfully added.";
            result.append(cellPhoneMessage).append("\n");
        }
        
        // Check if all validations passed
        if (checkUserName(username) && checkPasswordComplexity(password) && checkCellPhoneNumber(cellPhoneNumber)) {
            result.insert(0, "Registration successful!\n");
        } else {
            result.insert(0, "Registration failed. Please correct the following errors:\n");
        }
        
        return result.toString();
    }
    
    /**
     * Verifies login credentials
     * @param enteredUsername The username entered during login
     * @param enteredPassword The password entered during login
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }
    
    /**
     * Returns login status message
     * @param enteredUsername The username entered during login
     * @param enteredPassword The password entered during login
     * @return Success or failure message
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Getters and Setters
    public void setUsername(String username) {
        this.username = username;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    // Getter methods for messages (for testing)
    public String getUsernameMessage() {
        return usernameMessage;
    }
    
    public String getPasswordMessage() {
        return passwordMessage;
    }
    
    public String getCellPhoneMessage() {
        return cellPhoneMessage;
    }
}