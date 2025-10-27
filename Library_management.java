import java.util.ArrayList;

public class Library_management {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!\n");
    }

    public void displayAllBooks () {
        if (books.isEmpty()) {
            System.out.println("❌ No Book found.");
            return;
        }

        System.out.println("\n📋 Book List:");
        for (Book book : books) {
            book.displayInfo();
        }
        System.out.println();
    }

    public void removebook(String bookID) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookID().equalsIgnoreCase(bookID)) {
                books.remove(book);
                System.out.println("🗑️ Book removed successfully!\n");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ No student found with ID: " + bookID + "\n");
        }
    }

    public void searchBook(String bookID) {
        boolean found = false;
        for (Book book : books) {
            if (book.getBookID().equalsIgnoreCase(bookID)) {
                System.out.println("🗑✅  Book is successfully find ! \n details is -----!\n");
                System.out.println("📚 ========================");
                System.out.println("📖 Book ID: " + book.getBookID());
                System.out.println("📗 Book Name: " + book.getBookname());
                System.out.println("✍️  Author: " + book.getAuther());
                System.out.println("💰 Price: $" + book.getPrice());
                System.out.println("📊 Available Count: " + book.getCount());
                System.out.println("📚 ========================\n");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Book with ID '" + bookID + "' not found!\n");
        }
    }

    public void buyBook(String bookID) {
        System.out.println("\n🛒 Processing purchase...");
        boolean found = false;

        for (Book book : books) {
            if (book.getBookID().equalsIgnoreCase(bookID)) {
                found = true;

                if (book.getCount() > 0) {
                    book.setCount(book.getCount() - 1);  // Decrease count by 1
                    System.out.println("\n✅ Purchase Successful!");
                    System.out.println("🎉 ========================");
                    System.out.println("📖 Book Name: " + book.getBookname());
                    System.out.println("✍️  Author: " + book.getAuther());
                    System.out.println("💵 Amount Paid: $" + book.getPrice());
                    System.out.println("📊 Remaining Stock: " + book.getCount());
                    System.out.println("🎉 ========================");
                    System.out.println("🙏 Thank you for your purchase!\n");
                } else {
                    System.out.println("❌ Sorry! Book is out of stock.");
                    System.out.println("📭 Current stock: " + book.getCount() + "\n");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Book with ID '" + bookID + "' not found!");
            System.out.println("💡 Please check the Book ID and try again.\n");
        }
    }

}
