/**
 * Main class to demonstrate email validation
 * Tests various email formats using different validation methods
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Email Validator Demo ===\n");
        
        // Test emails - mix of valid and invalid
        String[] testEmails = {
            "user@example.com",           // Valid
            "john.doe@company.co.uk",     // Valid
            "test123@test-domain.org",    // Valid
            "invalid.email",              // Invalid - no @
            "@example.com",               // Invalid - starts with @
            "user@",                      // Invalid - no domain
            "user@@example.com",          // Invalid - double @
            "user @example.com",          // Invalid - contains space
            "user@domain",                // Invalid - no extension
            "user@domain.c",              // Invalid - extension too short
            "valid_email+tag@sub.domain.com"  // Valid
        };
        
        // Test each email with all three methods
        for (String email : testEmails) {
            System.out.println("Testing: " + email);
            System.out.println("  Regex Method:         " + 
                (EmailValidator.validateWithRegex(email) ? "✓ Valid" : "✗ Invalid"));
            System.out.println("  String Method:        " + 
                (EmailValidator.validateWithStringMethods(email) ? "✓ Valid" : "✗ Invalid"));
            System.out.println("  Detailed Validation:  " + 
                EmailValidator.validateWithDetails(email));
            System.out.println();
        }
        
        // Interactive example
        System.out.println("\n=== Try Your Own Email ===");
        System.out.println("To test your own email, modify the code and add:");
        System.out.println("String myEmail = \"your.email@example.com\";");
        System.out.println("System.out.println(EmailValidator.validateWithDetails(myEmail));");
    }
}
