import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        library.registerItem(new Book("B001", "Java Programming", "John Smith", 450));
        library.registerItem(new Magazine("M001", "Tech Monthly", 42));
        library.registerMember(new Member("Ahmed Ali", "MEM01", MembershipType.STUDENT));

        int choice;
        do {
            System.out.println("   BAYT AL HEKMA LIBRARY SYSTEM MENU    ");
            System.out.println("1. View catalogue");
            System.out.println("2. Register member");
            System.out.println("3. Borrow item");
            System.out.println("4. Return item");
            System.out.println("5. Renew loan");
            System.out.println("6. Search item by ID");
            System.out.println("7. View items by status");
            System.out.println("8. Pay outstanding fines");
            System.out.println("9. View all members");
            System.out.println("10. Library report");
            System.out.println("11. Mark item as lost");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    library.listCatalogue();
                    break;
                case 2:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter membership ID: ");
                    String mId = scanner.nextLine();
                    System.out.print("Select type (REGULAR, STUDENT, VIP): ");
                    MembershipType type = MembershipType.valueOf(scanner.nextLine().toUpperCase());
                    boolean regSuccess = library.registerMember(new Member(name, mId, type));
                    System.out.println(regSuccess ? "Member registered successfully." : "Registration failed (Duplicate ID or full).");
                    break;
                case 3:
                    System.out.print("Enter item ID: ");
                    String itemId = scanner.nextLine();
                    System.out.print("Enter member ID: ");
                    String memberId = scanner.nextLine();
                    boolean borrowSuccess = library.lendItem(itemId, memberId);
                    System.out.println(borrowSuccess ? "Item borrowed successfully." : "Borrowing failed.");
                    break;
                case 4:
                    System.out.print("Enter item ID to return: ");
                    String retItemId = scanner.nextLine();
                    System.out.print("Enter overdue days (0 if on time): ");
                    int days = scanner.nextInt();
                    library.returnItem(retItemId, days);
                    break;
                case 5:
                    System.out.print("Enter item ID to renew: ");
                    String renId = scanner.nextLine();
                    library.renewItem(renId);
                    break;
                case 6:
                    System.out.print("Enter item ID to search: ");
                    String searchId = scanner.nextLine();
                    LibraryItem foundItem = library.findItemByID(searchId);
                    if (foundItem != null) {
                        foundItem.display();
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;
                case 7:
                    System.out.print("Enter status (AVAILABLE, ON_LOAN, LOST): ");
                    ItemStatus status = ItemStatus.valueOf(scanner.nextLine().toUpperCase());
                    library.listItemsByStatus(status);
                    break;
                case 8:
                    System.out.print("Enter member ID: ");
                    String payMemId = scanner.nextLine();
                    System.out.print("Enter payment amount: ");
                    double amount = scanner.nextDouble();
                    Member m = library.findMemberByID(payMemId);
                    if (m != null) {
                        m.makePayment(amount);
                        System.out.println("Payment processed. Current balance: " + m.getBalanceOwed());
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;
                case 9:
                    library.listAllMembers();
                    break;
                case 10:
                    library.printReport();
                    break;
                case 11:
                    System.out.print("Enter item ID to mark as lost: ");
                    String lostId = scanner.nextLine();
                    boolean lostSuccess = library.markItemAsLost(lostId);
                    System.out.println(lostSuccess ? "Item marked as lost." : "Operation failed.");
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}