package tugas10;

public class Pesawat extends Kendaraan {

    public Pesawat(String nama, String jenis) {
        super(nama, jenis);
    }

    @Override
    public void informasi() {
        System.out.println("Pesawat: " + nama + " | Jenis: " + jenis);
    }
}
