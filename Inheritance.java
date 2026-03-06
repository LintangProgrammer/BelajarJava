class Kendaraan {
    String jenis;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }
}

class Mobil extends Kendaraan {
    String merek;

    public Mobil(String jenis, String merek) {
        super(jenis); // Memanggil konstruktor dari kelas induk (Kendaraan)
        this.merek = merek;
    }

    public void info() {
        System.out.println("Jenis: " + jenis );
        System.out.println("Merek: " + merek);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Mobil mobilSaya = new Mobil("Sedan", "Honda");
        mobilSaya.info(); // Output: Jenis: Sedan, Merek: Honda
    }
}
