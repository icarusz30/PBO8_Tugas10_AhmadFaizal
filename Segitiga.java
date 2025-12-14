package tugas10;

public class Segitiga extends Bentuk {
    double alas = 8, tinggi = 4;

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}
