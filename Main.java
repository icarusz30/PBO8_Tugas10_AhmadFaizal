package tugas10;

public class Main {
    public static void main(String[] args) {

        Kendaraan m = new Mobil("Avanza", "Darat");
        Kendaraan p = new Pesawat("Garuda", "Udara");
        Kendaraan k = new KapalLaut("Pelni", "Laut");

        m.informasi();
        p.informasi();
        k.informasi();
    }
}
