import java.util.Scanner;

public class Inventaris {
    public static void main(String[] args) {
       String namaProduk = "";
        String namaKategori = "";
        int stokbarang = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Tambah Produk");
        System.out.println("2. Tambah Kategori");
        System.out.println("3. Tambah Stok");
        System.out.println("4. Lihat Produk`");
        System.out.println("5. Keluar");
        System.out.print("Pilih opsi: ");


        
        switch (scanner.nextLine()) {

            // Case 1 // Tambah Produk Dan Juga Mengisi Data Produk Yang Baru Di Buat
            case "1":
                System.out.println("1. Masukan nama produk:");
                namaProduk = scanner.nextLine();
                System.out.println("Selesai Data Tersimpan");
                
             System.out.println("2. Masukan Nama Kategori Untuk Data Barang Yang Anda Sudah Buat:");
             namaKategori = scanner.nextLine();   

             System.out.println("3. Masukan Stok Barang Yang Anda Sudah Buat:");
             stokbarang = scanner.nextInt();

             System.out.println("Selesai Data Tersimpan");
             System.out.println("Tekan Enter Untuk Kembali Ke Menu Utama");
             String kembali = scanner.nextLine();
                kembali = scanner.nextLine();
                break;

                // Case 2 // Tambah Kategori
                case "2":
                System.out.println("1. Masukan nama kategori:");
                String namaKategori2 = scanner.nextLine();
                System.out.println("Selesai Data Tersimpan");
                System.out.println("Tekan Enter Untuk Kembali Ke Menu Utama");
                String kembali2 = scanner.nextLine();
                kembali2 = scanner.nextLine();
                break;
                
                // Case 3 // Tambah Stok
                case "3":
                System.out.println("Masukan Stok:");
                int stokbarang2 = scanner.nextInt();
                System.out.println("Selesai Data Tersimpan");
                System.out.println("Tekan Enter Untuk Kembali Ke Menu Utama");
                String kembali3 = scanner.nextLine();
                kembali3 = scanner.nextLine();
                break;

                // Case 4 // Lihat Produk
                case "4":
                System.out.println("Daftar Produk:");
                System.out.println("1. Nama Produk: " + namaProduk);
                System.out.println("   Kategori: " + namaKategori);
                System.out.println("   Stok: " + stokbarang);
                System.out.println("Tekan Enter Untuk Kembali Ke Menu Utama");
                String kembali4 = scanner.nextLine();
                kembali4 = scanner.nextLine();
                break;

                // Case 5 // Keluar
                case "5":
                System.out.println("Terima kasih telah menggunakan aplikasi inventaris!");
                break;

        }
        scanner.close();
    }
}
