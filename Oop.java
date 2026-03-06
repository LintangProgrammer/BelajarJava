// Ini Definisi class
class Mobil {
    String merek;
    String warna;

    // Ini Consttructor
    public Mobil(String merek, String warna) {
        this.merek = merek;
        this.warna = warna;
    }

    public void maju() {
        System.out.println("Mobil" + merek + "berwarna" + warna + "sedang maju");
    }
}

// Membuat Objek 
public class Oop {
    public static void main(String[] args) {
        Mobil mobilSaya = new Mobil("Toyota", "Merah");
        mobilSaya.maju(); 
        // Ouput nya akan menampilkan "Mobil Toyota berwarna Merah sedang maju" Hasil dari method maju() yang di panggil pada objek mobilsaya
    }
}