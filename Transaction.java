public class Transaction {
    private String transactionId;
    private Product product; 
    private int jumlah; 
    private double totalPrice;


    public Transaction(String transactionId, Product product, int jumlah){
        this.transactionId = transactionId; 
        this.product = product; 
        this.jumlah = jumlah; 
        this.totalPrice = product.getPrice() * jumlah;
    }

    public void cetakStruk(){
        System.out.println("\n=== STRUK TRANSAKSI ===");
        System.out.println("ID Transaksi: " + transactionId);
        System.out.println("Produk: " + product.getName());
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Total Harga: Rp " + totalPrice);
        System.err.println("=====================");
    }
}
