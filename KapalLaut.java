package tugas10;

public class KapalLaut extends Kendaraan {

    public KapalLaut(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    public void informasi() {
        System.out.println("Kapal Laut: " + nama + " | Jenis: " + jenis);
    }
}
