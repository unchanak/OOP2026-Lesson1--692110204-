public class Product {
    // ===== Part A - Lesson 1 (Task 3) =====
    // Do NOT write a constructor in Part A.
    // TODO 1: fields - String code, name; double price; int stock; String category
    String code;
    String name;
    String category;
    double price;
    int stock;


    // TODO 2: void printInfo()          prints exactly: P001 Notebook - 59.5 THB (stock: 20)
    void printinfo(){
        System.out.print(code + name + "-" + price +"(" +stock +")");
    }

    // TODO 3: boolean isInStock()       true when stock > 0
    boolean isInStock() {
        return stock > 0;
    }

    // TODO 4: void sell(int quantity)   stock -= quantity, only if 0 < quantity <= stock
    void sell(int quantity) {
       if(stock < 0 && quantity<=stock) {
           stock -= quantity;
       }
    }

    // TODO 5: double totalValue()       returns price * stock
    double totalValua() {
        return price*stock;
    }
    // ===== Part B - Lesson 2 (Task 4) =====
    // TODO 6: Product(String code, String name, double price, int stock, String category)
    //         use this.field = field
    public Product(String code,String name,double price, int stock,String category) {
        this.code = code;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.category = category;
    }
    // TODO 7: Product(String code, String name, double price)
    //         stock is 0, category is "General" - call this(...) on the first line
    public Product(String code, String name, double price) {
        this.code = code;
        this.name = name;
        this.stock = 0;
        this.price = price;
        this.category = "General";
    }
    // TODO 8: Product()
    //         this("P000", "Unnamed", 0.0)
    public Product() {
        this("P000","Unnamed",0.0);
    }
}
