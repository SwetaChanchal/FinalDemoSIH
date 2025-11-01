import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Simple Email Validator for beginners
 * Validates email format using both regex and string methods
 */
public class EmailValidator {
    
    // Simple regex pattern for email validation
    // Pattern: username@domain.extension
    private static final String EMAIL_PATTERN = 
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    /**
     * Method 1: Validate email using Regular Expression
     * This is the most common and reliable method
     */
    public static boolean validateWithRegex(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
    
    /**
     * Method 2: Validate email using String methods
     * This is a simpler approach for beginners to understand
     */
    public static boolean validateWithStringMethods(String email) {
        // Check if email is null or empty
        if (email == null || email.isEmpty()) {
            return false;
        }
        
        // Check if email contains exactly one @ symbol
        int atIndex = email.indexOf('@');
        if (atIndex == -1 || atIndex != email.lastIndexOf('@')) {
            return false; // No @ or multiple @ symbols
        }
        
        // Check if @ is not at the beginning
        if (atIndex == 0) {
            return false;
        }
        
        // Check if there's a dot after @
        int dotIndex = email.indexOf('.', atIndex);
        if (dotIndex == -1) {
            return false; // No dot after @
        }
        
        // Check if dot is not immediately after @
        if (dotIndex == atIndex + 1) {
            return false;
        }
        
        // Check if there's at least 2 characters after the last dot
        int lastDotIndex = email.lastIndexOf('.');
        if (lastDotIndex >= email.length() - 2) {
            return false;
        }
        
        // Check for spaces
        if (email.contains(" ")) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Method 3: Detailed validation with explanation
     * Returns a message explaining why the email is valid or invalid
     */
    public static String validateWithDetails(String email) {
        if (email == null || email.isEmpty()) {
            return "Invalid: Email is empty";
        }
        
        if (email.contains(" ")) {
            return "Invalid: Email contains spaces";
        }
        
        int atIndex = email.indexOf('@');
        if (atIndex == -1) {
            return "Invalid: Email must contain @ symbol";
        }
        
        if (atIndex != email.lastIndexOf('@')) {
            return "Invalid: Email contains multiple @ symbols";
        }
        
        if (atIndex == 0) {
            return "Invalid: Email cannot start with @";
        }
        
        String username = email.substring(0, atIndex);
        String domain = email.substring(atIndex + 1);
        
        if (username.isEmpty()) {
            return "Invalid: Username part is empty";
        }
        
        if (domain.isEmpty()) {
            return "Invalid: Domain part is empty";
        }
        
        if (!domain.contains(".")) {
            return "Invalid: Domain must contain a dot (.)";
        }
        
        int lastDotIndex = domain.lastIndexOf('.');
        if (lastDotIndex == 0) {
            return "Invalid: Domain cannot start with a dot";
        }
        
        if (lastDotIndex == domain.length() - 1) {
            return "Invalid: Domain cannot end with a dot";
        }
        
        String extension = domain.substring(lastDotIndex + 1);
        if (extension.length() < 2) {
            return "Invalid: Domain extension must be at least 2 characters";
        }
        
        return "Valid: Email format is correct";
    }
}
