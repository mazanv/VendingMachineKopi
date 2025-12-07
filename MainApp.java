import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VendingMachine vm = new VendingMachine();

        // tambahkan produk awal 
        vm.tambahProduk(new Product("P1", "Americano", 12000, 10));
        vm.tambahProduk(new Product("P2", "Butterscotch Latte", 23000, 8));
        vm.tambahProduk(new Product("P3", "Cocona Matha Oat Latte", 25000, 4));
        vm.tambahProduk(new Product("P4", "Salted Caramel Macchiato", 30000, 10));
        vm.tambahProduk(new Product("P5", "Rose Oat Latte", 15000, 10));
        vm.tambahProduk(new Product("P6", "Matcha Espresso",170000, 10));

        int option;

        do{
            System.out.println("\n=== MENU KOPI VENDING MACHINE ===");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Beli Produk");
            System.out.println("3. Menu Petugas");
            System.out.println("0. Keluar");
            System.out.println("Pilih menu: ");
            option = sc.nextInt();

            switch(option){
                case 1 -> vm.tampilkanSemuaProduk();

                case 2 -> {
                    System.out.print("Masukkan ID Produk    : ");
                    String id = sc.next();

                    System.out.print("Jumlah    : ");
                    int qty = sc.nextInt();

                    boolean berhasil = vm.prosesPembelian(id, qty);

                    if(berhasil){
                        Transaction t = new Transaction("T001", vm.cariProdukById(id), qty);
                        t.cetakStruk();
                    }else{
                        System.err.println("Pembelian gagal! Stok tidak cukup atau produk tidak ditemukan!");

                    }
                }
                case 3-> {
                    int adminMenu;
                    do { 
                        System.out.println("\n=== MENU PETUGAS ===");
                        System.out.println("1. Hapus Produk");
                        System.out.println("2. Tambah Stok");
                        System.out.println("3. Edit Harga");
                        System.out.println("0. Kembali");
                        System.out.print("Pilih menu: ");
                        adminMenu = sc.nextInt();

                        switch(adminMenu){
                            case 1-> {
                                System.out.print("Masukkan ID Produk yang akan dihapus: ");
                                String id = sc.next();
                                if(vm.hapusProduk(id))
                                    System.out.println("Produk Berhasil di Hapus!");
                                else
                                    System.out.println("Produk Tidak Ditemukan!");
                            }
                            case 2  -> {
                                System.out.print("Masukkan ID Produk: ");
                                String id = sc.next();
                                System.out.print("Tambah stok berapa: ");
                                int tambah = sc.nextInt();
                                if(vm.tambahStock(id, tambah))
                                    System.out.println("Stok Berhasil ditambahkan.");
                                else 
                                    System.out.println("Produk tidak ditemukan!");
                            }

                             case 3 -> {
                                System.out.print("Masukkan ID produk: ");
                                String id = sc.next();
                                System.out.print("Harga baru: ");
                                double harga = sc.nextDouble();
                                if(vm.editHarga(id, harga))
                                    System.out.println("Harga berhasil diperbarui.");
                                else
                                    System.out.println("Produk tidak ditemukan.");
                            }
                            case 0 -> System.out.println("Kembali ke menu utama.");
                            default -> System.out.println("Pilihan tidak valid!");

                        }

                    
                    }while(adminMenu != 0);
                }

                case 0 -> System.out.println("Terima kasih");
                default ->System.out.println("Menu tidak valid");

            }
        
        } while(option != 0);
    }

}
