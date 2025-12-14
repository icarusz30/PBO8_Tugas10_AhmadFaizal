package tugas10;

public class Komik extends Produk {
    protected int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman : " + jumlahHalaman);
    }
}
