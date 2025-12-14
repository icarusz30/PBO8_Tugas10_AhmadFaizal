package tugas10;

public class MainBentuk {
    public static void main(String[] args) {
        Bentuk[] b = {
            new PersegiPanjang(),
            new BujurSangkar(),
            new Segitiga(),
            new Lingkaran()
        };

        for (Bentuk x : b) {
            System.out.println("Luas = " + x.luas());
        }
    }
}
