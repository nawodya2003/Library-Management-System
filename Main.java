import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library_management manager = new Library_management();

        while (true) {
            System.out.println("📚===== Library Management System =====📚");
            System.out.println("1️⃣  Add Book       ➕ ");
            System.out.println("2️⃣  View All Books 📖   ");
            System.out.println("3️⃣  Remove Book    ❌");
            System.out.println("4️⃣  Search Book    🔍");
            System.out.println("5️⃣  Buy Book       🛒");
            System.out.println("6️⃣  Exit           🚪");
            System.out.print("👉 Choose an option: :- ");


            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("🆔 Enter Book ID: ");
                    String BookID = scanner.nextLine();

                    System.out.print("📘 Enter Book Name: ");
                    String name = scanner.nextLine();

                    System.out.print("👨‍🏫 Enter Book Author: ");
                    String Auther = scanner.nextLine();

                    System.out.print("💰 Enter Book Price: ");
                    double Price = scanner.nextInt();

                    System.out.print("🔢 Enter Book Count: ");
                    int Count = scanner.nextInt();

                    Book newBook = new Book(name, Price, BookID, Count, Auther);
                    manager.addBook(newBook);
                    break;

                case 2:
                    System.out.println("📚 Displaying All Books:");
                    manager.displayAllBooks();
                    break;

                case 3:
                    System.out.print("🗑️ Enter Book ID to Remove: ");
                    String removebook = scanner.nextLine();
                    manager.removebook(removebook);
                    break;

                case 4:
                    System.out.print("🔍 Enter Book ID to Search: ");
                    String searchId = scanner.nextLine();
                    manager.searchBook(searchId);
                    break;

                case 5:
                    System.out.print("🛒 Enter Book ID to Buy: ");
                    String buyId = scanner.nextLine();
                    manager.buyBook(buyId);
                    break;

                case 6:
                    System.out.println("👋 Exiting program... Have a great day! 📖");
                    scanner.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice! Please try again.\n");


            }
        }
    }
}
