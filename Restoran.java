import java.util.Scanner;
public class Restoran {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Selamat Datang Di Restoran Kami");
        System.out.println(" Daftar Menu Dan Juga Harga :" );
             
            // Output Daftar Menu 
            System.out.printf("%-3s %-25s Rp %,d%n", "1.", "Nasi Goreng" ,18000);
            System.out.printf("%-3s %-25s Rp %,d%n", "2.", "Nasi Goreng Spesial", 24000);
            System.out.printf("%-3s %-25s Rp %,d%n", "3.", "Nasi Goreng Istimewa" ,32000);
            System.out.printf("%-3s %-25s Rp %,d%n", "4.", "Nasi Goreng Udang", 38000);
            System.out.printf("%-3s %-25s Rp %,d%n", "5.", "Ayam Kalasan", 22000);
            System.out.printf("%-3s %-25s Rp %,d%n", "6.", "Ayam Asam Manis", 20000);
            System.out.printf("%-3s %-25s Rp %,d%n", "7.", "Ayam Kecap" ,25000);
            System.out.printf("%-3s %-25s Rp %,d%n", "8.", "Ayam Goreng" ,23000);
            // %(%-3s Memberikan 3 Karakter) Untuk Memberikan String 
            // %-25sString 25 karakter, rata kiri
            // Rp %,dAngka dengan pemisah ribuan (18,000)
            // %n Pindah Baris 

            // Pilihan Pemesanan
                      
            switch (Scanner.nextLine()) {
                case "1":
                String pilihan;
            do {
                System.out.print("Apakah Anda Ingin Memesan : ? (Kembali/Pesan)");
                pilihan = Scanner.nextLine();
            } while (pilihan.equalsIgnoreCase("Kembali"));
            
                case "2":
                int nomorAntrian = 0;
                    nomorAntrian++;  // Increment: nomorAntrian = 1
                    System.out.println("[Operator Increment] Nomor Antrian Anda : " + nomorAntrian);

                    int sisaMeja = 10;
                    sisaMeja--;  // Decrement: sisaMeja = 9
                    System.out.println("[Operator Decrement] Sisa Meja Tersedia : " + sisaMeja);

                System.out.println("Masukan Nama Menu : ");
                String pilihMenu = Scanner.nextLine();

                System.out.println("Masukan Nama Anda : ");
                String nama = Scanner.nextLine();
               

                System.out.print("Masukan Jumlah    : ");
                int jumlah = Scanner.nextInt();

                 System.out.print("Harga : ");
                 Double harga = Scanner.nextDouble();

                 System.out.print("Bayar : ");
                 Double bayar = Scanner.nextDouble();                 

                 System.out.println("Menu Yang Di Pesan :" + pilihMenu);
                 System.out.println("Jumlah Pesanan :" + jumlah);
                 System.out.println("Nama Pemesan : " + nama );
                 System.out.println("Harga Menu Yang Anda Pesan :" + harga );
                 System.out.println("Anda Membayar" + bayar);
                 Double total = harga * jumlah; 
                 System.out.println("Total :" + total) ;

                 boolean uangCukup = bayar >= total;           // cek apakah uang cukup
                 boolean bayarPas  = bayar == total;           // cek apakah pas
                 boolean adaKembalian = uangCukup && !bayarPas; // && dan ! (NOT)

                System.out.println("Terima kasih!");

                // Kembali Jika uang Lebih
                if (total >= bayar) {
                    Double kembalian = total - bayar;
                    System.out.println("Ini Kembalian Anda " + kembalian);
                // Jika Uang Kurang                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
                } else if (bayar >= total ) {
                    Double kurang = total - bayar;
                    System.out.println("Uang Anda Kurang" + "%-3" + kurang);
                } 
                else {
                    System.out.println("Uang Anda Tidak Mencukupi");
                }

                
                case "3":
                int pilih;
                do {
                    System.out.println("Ada Yang Ingin Di Pesan Lagi? ");
                    System.out.println("1. Ya");
                    System.out.println("2. Tidak");
                    pilih = Scanner.nextInt();
                } while (pilih != 1);

                // for (int i = 1; i <= 5; i++) {
                // System.out.println("Angka ke-" + i);
                // }
                // Operator Ternary untuk set pesanLagi
            // pesanLagi = jawab.equalsIgnoreCase("ya") ? true : false;
                
        }

        Scanner.close();
    }
}


