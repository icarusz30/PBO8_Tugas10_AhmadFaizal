package tugas10;

public class PersegiPanjang extends Bentuk {
    double panjang = 10, lebar = 5;

    @Override
    public double luas() {
        return panjang * lebar;
    }
}
