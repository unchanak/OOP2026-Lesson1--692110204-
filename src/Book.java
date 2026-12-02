public class Book {
    // ===== Part A - Lesson 1 (Task 2) =====
    // Do NOT write a constructor in Part A.
    // TODO 1: fields - String isbn, title, author; int year; boolean available = true
    String isbn,title ,author;
    int year;
    boolean available;

    // TODO 2: void printInfo()      prints exactly: Java Basics by Suda (2024)
    void printinfo() {
        System.out.print(isbn + " by " +author + "(" +year+")" );
    }

    // TODO 3: boolean isAvailable() returns available
    boolean isAvailable() {
        return available;
    }

    // TODO 4: void borrow()         sets available to false
    void borrow() {
        boolean available = false;
    }
    // TODO 5: void returnBook()     sets available to true
    void  returnBook() {
        boolean available = true;
    }

    // ===== Part B - Lesson 2 (Task 4) =====
    // TODO 6: Book(String isbn, String title, String author, int year)
    //         use this.field = field; available is true
   public Book(String isbn,String title,String author,int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    // TODO 7: Book(String title, String author, int year)
    //         isbn is "N/A" - call this(...) on the first line
    public Book(String title,String author,int year){
        this("N/A",title,author,year);

    }

    // TODO 8: Book()
    //         this("N/A", "Untitled", "Unknown", 0)

    public Book(){
        this("N/A","Untitled","Unknown",0);
    }
}
