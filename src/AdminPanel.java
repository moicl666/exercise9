import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    private List<RegisteredUsers> registeredUsersList;

    public AdminPanel() {
        this.registeredUsersList = new ArrayList<>();
    }

    public void userManagementOptions() {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===========================================");
            System.out.println("Welcome to E-Ryder Administrator Panel.");
            System.out.println("What do you want to do?");
            System.out.println("1. Add New Users");
            System.out.println("2. View Registered Users");
            System.out.println("3. Remove Registered Users");
            System.out.println("4. Update Registered Users");
            System.out.println("5. EXIT");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addNewUsers();
                    break;
                case 2:
                    viewRegisteredUsers();
                    break;
                case 3:
                    removeRegisteredUsers();
                    break;
                case 4:
                    updateRegisteredUsers();
                    break;
                case 5:
                    System.out.println("Exiting the program. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }

        scanner.close();
    }

    private void addNewUsers() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many users would you like to add? ");
        int numberOfUsers = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numberOfUsers; i++) {
            System.out.println("\n=== Adding User " + (i + 1) + " ===");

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

            for (int j = 0; j < 3; j++) {
                System.out.println("\n--- Trip " + (j + 1) + " Details ---");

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

                lastThreeTrips[j] = tripDetails.toString();
            }

            RegisteredUsers newUser = new RegisteredUsers(fullName, emailAddress,
                    dateOfBirth, cardNumber,
                    cardExpiryDate, cardProvider,
                    cvv, userType, lastThreeTrips);

            registeredUsersList.add(newUser);
            System.out.println("User " + (i + 1) + " added successfully!");
        }

        System.out.println("\nAll " + numberOfUsers + " user(s) added successfully!");
    }

    private void viewRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to display");
            return;
        }

        System.out.println("\n=== Registered Users List ===");
        for (RegisteredUsers user : registeredUsersList) {
            System.out.println("\n-----------------------------------");
            System.out.println(user.toString());
        }
        System.out.println("\n===================================");
    }

    private void removeRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to remove");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the email address of the user to remove: ");
        String emailToRemove = scanner.nextLine();

        boolean userFound = false;
        Iterator<RegisteredUsers> iterator = registeredUsersList.iterator();

        while (iterator.hasNext()) {
            RegisteredUsers user = iterator.next();
            if (user.getEmailAddress().equalsIgnoreCase(emailToRemove)) {
                iterator.remove();
                System.out.println("User with email " + emailToRemove + " has been removed successfully!");
                userFound = true;
                break;
            }
        }

        if (!userFound) {
            System.out.println("No user found with this email address");
        }
    }

    private void updateRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("No registered users to update");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the email address of the user to update: ");
        String emailToUpdate = scanner.nextLine();

        RegisteredUsers userToUpdate = null;

        for (RegisteredUsers user : registeredUsersList) {
            if (user.getEmailAddress().equalsIgnoreCase(emailToUpdate)) {
                userToUpdate = user;
                break;
            }
        }

        if (userToUpdate == null) {
            System.out.println("No user found with this email address");
            return;
        }

        System.out.println("\n=== Updating User: " + userToUpdate.getFullName() + " ===");
        System.out.println("(Press ENTER to keep old value, enter 0 for numeric fields)");

        System.out.print("Type new full name: ");
        String fullName = scanner.nextLine();
        if (!fullName.isEmpty()) {
            userToUpdate.setFullName(fullName);
        }

        System.out.print("Type new email address: ");
        String emailAddress = scanner.nextLine();
        if (!emailAddress.isEmpty()) {
            userToUpdate.setEmailAddress(emailAddress);
        }

        System.out.print("Type new date of birth (YYYY-MM-DD): ");
        String dateOfBirth = scanner.nextLine();
        if (!dateOfBirth.isEmpty()) {
            userToUpdate.setDateOfBirth(dateOfBirth);
        }

        System.out.print("Type new card number (0 for no change): ");
        String cardNumberStr = scanner.nextLine();
        if (!cardNumberStr.equals("0")) {
            userToUpdate.setCardNumber(Long.parseLong(cardNumberStr));
        }

        System.out.print("Type new card expiry date (MM/YY): ");
        String cardExpiryDate = scanner.nextLine();
        if (!cardExpiryDate.isEmpty()) {
            userToUpdate.setCardExpiryDate(cardExpiryDate);
        }

        System.out.print("Type new card provider (Visa/MasterCard/Amex): ");
        String cardProvider = scanner.nextLine();
        if (!cardProvider.isEmpty()) {
            userToUpdate.setCardProvider(cardProvider);
        }

        System.out.print("Type new CVV (0 for no change): ");
        String cvvStr = scanner.nextLine();
        if (!cvvStr.equals("0")) {
            userToUpdate.setCvv(Integer.parseInt(cvvStr));
        }

        System.out.print("Type new user type (Regular/Premium): ");
        String userType = scanner.nextLine();
        if (!userType.isEmpty()) {
            userToUpdate.setUserType(userType);
        }

        System.out.println("\nUser updated successfully!");
    }
}
