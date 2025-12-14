package tugas10;

public class Games extends Produk {
    protected int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main : " + waktuMain + " jam");
    }
}
