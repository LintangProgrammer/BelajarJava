import java.util.Scanner;

public class Coba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan Nama Anda: ");
        String nama = scanner.nextLine();


        int pilih;
        do { 
            System.out.println("1. Menu");
            System.out.println("2. Edit");
            pilih = scanner.nextInt();
        } while (pilih != 1 );
        System.out.println("Lanjut Ke Menu");
        scanner.nextLine();

        System.out.println("Halaman");
        System.out.println("1. Tambah Barang");

        String menu = scanner.nextLine();
        switch (menu) {
            case "1": 
            System.out.println("Masukan Nama Barang");
             String namaBarang = scanner.nextLine();
             System.out.println("Nama Barang: " + namaBarang);
              break;

             case "2":
            System.out.println("Masukan Data Kategori");
            String kategori = scanner.nextLine();
            System.out.println("Nama Kategori" + kategori);
            break;
            
            case "3":
            System.out.println("Masukan Stok");
            String tambahStok = scanner.nextLine();
            System.out.println("Jumlah Stok: " + tambahStok);
             break;
            

            case "4":
            System.out.println("Kembali Ke Menu / Edit Ulang");
            

            String pilihan;
            do { 
                System.out.println("Selesai");
                System.out.println("Edit");
                pilihan = scanner.nextLine();

                System.out.println("Edit Ulang Nama Barang");
                pilihan = scanner.nextLine();

                System.out.println("Edit Ulang Nama Kategori");
                pilihan = scanner.nextLine();

                System.out.println("Edit Ulang Stok");
                pilihan = scanner.nextLine();

            } while (pilihan == "Selesai");
            System.out.println("Program Selesai");
            
            break;
        }
        scanner.close();
    }
}