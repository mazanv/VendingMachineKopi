import java.util.ArrayList;

public class VendingMachine {
   private ArrayList<Product> products = new ArrayList<>();
   
   // tambahkan produk ke vending machine
   public void tambahProduk(Product p){
    products.add(p);
   }

   // menampilkan daftar semua produk 
   public void tampilkanSemuaProduk(){
    System.err.println("\n=== Dafatar Produk Vending Machine ===");
    for(Product p : products){
        p.tampilkanInfo();
    }
   }

   // mencari produk berdasarkan id 
   public Product cariProdukById(String id){
    for (Product p : products){
        if (p.getId().equalsIgnoreCase(id)){
            return p;
        }
    }
    return null;
   }
   
   // memproses pembelian 
   public boolean prosesPembelian(String id, int jumlah){
    Product p = cariProdukById(id);
    if(p == null) return false; 

    if(p.getStock() < jumlah) return false;

    p.kurangiStock(jumlah);
    return true;
   }
   
   
   // FITUR PETUGAS 
   public boolean hapusProduk(String id){
    Product p = cariProdukById(id);
    if(p == null) return false; 

    products.remove(p);
    return true;
   }

   public boolean tambahStock(String id, int jumlahTaambah){
    Product p = cariProdukById(id);
    if(p == null) return false; 

    p.setStock(p.getStock() + jumlahTaambah);
    return true;
   }

   public boolean editHarga(String id, double hargaBaru){
    Product p = cariProdukById(id);
    if(p == null) return false;
    p.setPrice(hargaBaru);
    return true;
   }

}
