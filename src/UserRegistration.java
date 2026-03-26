import java.util.Scanner;

public class UserRegistration {
    protected String fullName;
    protected String emailAddress;
    protected String dateOfBirth;
    protected long cardNumber;
    protected String cardExpiryDate;
    protected String cardProvider;
    protected int cvv;
    protected String userType;

    public UserRegistration() {
    }

    public UserRegistration(String fullName, String emailAddress, String dateOfBirth,
                            long cardNumber, String cardExpiryDate, String cardProvider,
                            int cvv, String userType) {
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.dateOfBirth = dateOfBirth;
        this.cardNumber = cardNumber;
        this.cardExpiryDate = cardExpiryDate;
        this.cardProvider = cardProvider;
        this.cvv = cvv;
        this.userType = userType;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public long getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(long cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardExpiryDate() {
        return cardExpiryDate;
    }

    public void setCardExpiryDate(String cardExpiryDate) {
        this.cardExpiryDate = cardExpiryDate;
    }

    public String getCardProvider() {
        return cardProvider;
    }

    public void setCardProvider(String cardProvider) {
        this.cardProvider = cardProvider;
    }

    public int getCvv() {
        return cvv;
    }

    public void setCvv(int cvv) {
        this.cvv = cvv;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    @Override
    public String toString() {
        return "Name: " + fullName + ", Email: " + emailAddress +
                ", DOB: " + dateOfBirth + ", Card: " + cardNumber +
                ", Expiry: " + cardExpiryDate + ", Provider: " + cardProvider +
                ", CVV: " + cvv + ", Type: " + userType;
    }

    public static UserRegistration registerUser() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== User Registration ===");

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter email address: ");
        String emailAddress = scanner.nextLine();

        System.out.print("Enter date of birth (YYYY-MM-DD): ");
        String dateOfBirth = scanner.nextLine();

        System.out.print("Enter card number: ");
        long cardNumber = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter card expiry date (MM/YY): ");
        String cardExpiryDate = scanner.nextLine();

        System.out.print("Enter card provider (Visa/MasterCard/Amex): ");
        String cardProvider = scanner.nextLine();

        System.out.print("Enter CVV: ");
        int cvv = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter user type (Regular/Premium): ");
        String userType = scanner.nextLine();

        scanner.close();

        return new UserRegistration(fullName, emailAddress, dateOfBirth,
                cardNumber, cardExpiryDate, cardProvider,
                cvv, userType);
    }
}
