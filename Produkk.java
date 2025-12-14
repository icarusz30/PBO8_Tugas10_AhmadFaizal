package tugas10;

public abstract class Produkk {
    protected String judul;
    protected String penulis;

    public Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public abstract void getInfoProdukk();
}
