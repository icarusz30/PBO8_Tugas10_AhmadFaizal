package tugas10;

public class Mobil extends Kendaraan {

    public Mobil(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    public void informasi() {
        System.out.println("Mobil: " + nama + " | Jenis: " + jenis);
    }
}
