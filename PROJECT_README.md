# Java Email Validator Project

A beginner-friendly Java project that validates email formats using regular expressions and string methods.

## 📁 Project Structure

```
/vercel/sandbox/
├── src/
│   ├── EmailValidator.java  # Email validation logic
│   └── Main.java            # Demo program
└── PROJECT_README.md        # This file
```

## 🎯 Features

This project demonstrates **3 different methods** to validate email addresses:

1. **Regex Method** - Uses regular expressions (most reliable)
2. **String Methods** - Uses basic string operations (easier to understand)
3. **Detailed Validation** - Provides specific error messages

## 🚀 How to Run

### Step 1: Compile the Java files
```bash
javac src/*.java
```

### Step 2: Run the program
```bash
java -cp src Main
```

## 📖 Understanding the Code

### EmailValidator.java

#### Method 1: Regular Expression
```java
EmailValidator.validateWithRegex(email)
```
- Uses pattern: `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$`
- Returns: `true` if valid, `false` if invalid

#### Method 2: String Methods
```java
EmailValidator.validateWithStringMethods(email)
```
- Checks for:
  - Exactly one `@` symbol
  - At least one `.` after `@`
  - No spaces
  - Proper positioning of characters
- Returns: `true` if valid, `false` if invalid

#### Method 3: Detailed Validation
```java
EmailValidator.validateWithDetails(email)
```
- Returns a descriptive message explaining why the email is valid or invalid
- Great for learning and debugging

## 📝 Example Usage

```java
String email = "user@example.com";

// Method 1: Regex
boolean isValid = EmailValidator.validateWithRegex(email);
System.out.println(isValid); // true

// Method 2: String methods
boolean isValid2 = EmailValidator.validateWithStringMethods(email);
System.out.println(isValid2); // true

// Method 3: Detailed
String result = EmailValidator.validateWithDetails(email);
System.out.println(result); // "Valid: Email format is correct"
```

## ✅ Valid Email Examples

- `user@example.com`
- `john.doe@company.co.uk`
- `test123@test-domain.org`
- `valid_email+tag@sub.domain.com`

## ❌ Invalid Email Examples

- `invalid.email` - No @ symbol
- `@example.com` - Starts with @
- `user@` - No domain
- `user@@example.com` - Multiple @ symbols
- `user @example.com` - Contains space
- `user@domain` - No extension
- `user@domain.c` - Extension too short

## 🎓 Learning Points

### Regular Expressions (Regex)
- `^` - Start of string
- `$` - End of string
- `[A-Za-z0-9+_.-]+` - One or more allowed characters
- `@` - Literal @ symbol
- `\\.` - Literal dot (escaped)
- `{2,}` - At least 2 characters

### String Methods Used
- `indexOf()` - Find position of character
- `lastIndexOf()` - Find last occurrence
- `substring()` - Extract part of string
- `contains()` - Check if string contains substring
- `isEmpty()` - Check if string is empty
- `length()` - Get string length

## 🔧 Customization

To test your own emails, modify `Main.java`:

```java
String myEmail = "your.email@example.com";
System.out.println(EmailValidator.validateWithDetails(myEmail));
```

## 📚 Next Steps

1. Add more validation rules (e.g., check for specific domains)
2. Create a GUI interface using Swing
3. Read emails from a file and validate them
4. Add unit tests using JUnit
5. Handle international email addresses

## 💡 Tips for Beginners

- Start with the **String Methods** approach - it's easier to understand
- Use the **Detailed Validation** method to see exactly what's wrong
- The **Regex Method** is industry-standard and most reliable
- Email validation can be complex - this is a simplified version
- For production apps, consider using libraries like Apache Commons Validator

## 🐛 Common Issues

**Issue**: `javac: command not found`
- **Solution**: Install Java JDK (Java Development Kit)

**Issue**: `Error: Could not find or load main class Main`
- **Solution**: Make sure you're running from the correct directory with `-cp src`

**Issue**: Class file not found
- **Solution**: Compile the files first with `javac src/*.java`

## 📄 License

This is a learning project - feel free to use and modify as needed!
