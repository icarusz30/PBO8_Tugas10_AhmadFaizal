package tugas10;

public class Produk2 {
    protected String judul;
    protected String penulis;

    public Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void getInfoProduk2() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}
