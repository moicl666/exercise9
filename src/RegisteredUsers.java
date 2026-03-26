import java.util.Scanner;

public class RegisteredUsers extends UserRegistration {
    private String[] lastThreeTrips;

    public RegisteredUsers() {
        super();
        this.lastThreeTrips = new String[3];
    }

    public RegisteredUsers(String fullName, String emailAddress, String dateOfBirth,
                           long cardNumber, String cardExpiryDate, String cardProvider,
                           int cvv, String userType, String[] lastThreeTrips) {
        super(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate,
                cardProvider, cvv, userType);
        this.lastThreeTrips = lastThreeTrips;
    }

    public String[] getLastThreeTrips() {
        return lastThreeTrips;
    }

    public void setLastThreeTrips(String[] lastThreeTrips) {
        this.lastThreeTrips = lastThreeTrips;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("\nLast Three Trips:");

        if (lastThreeTrips != null) {
            for (int i = 0; i < lastThreeTrips.length; i++) {
                if (lastThreeTrips[i] != null) {
                    sb.append("\n  Trip ").append(i + 1).append(": ").append(lastThreeTrips[i]);
                }
            }
        }

        return sb.toString();
    }

    public static RegisteredUsers registerUserWithTrips() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== User Registration with Trip History ===");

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

        String[] lastThreeTrips = new String[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("\n--- Trip " + (i + 1) + " Details ---");

            System.out.print("Enter trip date (YYYY-MM-DD): ");
            String tripDate = scanner.nextLine();

            System.out.print("Enter source: ");
            String source = scanner.nextLine();

            System.out.print("Enter destination: ");
            String destination = scanner.nextLine();

            System.out.print("Enter fare: ");
            double fare = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter feedback (or press ENTER for none): ");
            String feedback = scanner.nextLine();
            if (feedback.isEmpty()) {
                feedback = "NULL";
            }

            StringBuilder tripDetails = new StringBuilder();
            tripDetails.append("Date: ").append(tripDate);
            tripDetails.append(", Source: ").append(source);
            tripDetails.append(", Destination: ").append(destination);
            tripDetails.append(", Fare: $").append(fare);
            tripDetails.append(", Feedback: ").append(feedback);

            lastThreeTrips[i] = tripDetails.toString();
        }

        scanner.close();

        return new RegisteredUsers(fullName, emailAddress, dateOfBirth,
                cardNumber, cardExpiryDate, cardProvider,
                cvv, userType, lastThreeTrips);
    }
}
