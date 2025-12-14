package tugas10;

public abstract class Kendaraan {
    protected String nama;
    protected String jenis;

    public Kendaraan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    public abstract void informasi();
}
