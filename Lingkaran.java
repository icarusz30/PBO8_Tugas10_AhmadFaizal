package tugas10;

public class Lingkaran extends Bentuk {
    double r = 7;

    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}
