
public class Book {
    private String Bookname;
    private double Price;
    private String BookID;
    private String Auther;
    private int Count;



    // Constructor
    public Book(String Bookname ,double Price, String BookID, int Count, String Auther) {
        this.Bookname = Bookname;
        this.Price = Price;
        this.BookID = BookID;
        this.Count = Count;
        this.Auther = Auther;
    }

    // Getters and Setters
    public String getBookID() {
        return BookID;
    }
    public void   setBookID(String BookID) {
        this.BookID = BookID;
    }

    public double getPrice() { return Price; }
    public void setPrice(double Price) {
        this.Price = Price;
    }

    public String getBookname() { return Bookname;}
    public void setBookname(String Bookname) { this.Bookname = Bookname; }

    public String getAuther() {return Auther;}
    public void setAuther(String Auther) {this.Auther = Auther;}

    public int getCount() {return Count;}
    public void setCount(int Count) {this.Count = Count;}



    // Display info
    public void displayInfo() {
        System.out.println( "📖 Book ID: " + BookID + " | " +
                            "📗 Book Name: " + Bookname + " | " +
                            "✍️  Author: " + Auther + " | " +
                            "💰 Price: $" + Price + " | " +
                            "📊 Available Count: " + Count + " | " +
                            "📚 ========================");

    }
}
