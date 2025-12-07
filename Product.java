public class Product{
    private String id; 
    private String name; 
    private double price; 
    private int stock; 


    // constructor utama
    public Product(String id, String name, double price, int stock){
        this.id = id; 
        this.name = name; 
        this.price = price; 
        this.stock = stock; 
    }

    // constructor overloading (stock default 10)
    public Product(String id, String name, double price){
        this(id, name, price, 10);
    }
    // getter and setter 
    public String getId() { 
        return id; 
    }
    public String getName() { 
        return name; 
    }
    public double getPrice() { 
        return price; 
    }
    public int getStock() { 
        return stock; 
    }

    public void setPrice(double price) { 
        this.price = price; 
    }

    public void setStock(int stock){
        this.stock = stock;
    }

    // behavior method
    public void tampilkanInfo(){
        System.out.println(id + " | " + name + " | Rp " + price + " | Stok: " + stock);

    }

    public void kurangiStock(int jumlah){
        this.stock -= jumlah; 

    }

    public void tambahStock(int jumlah){
        this.stock += 1; 
    }

}