package TUGAS1;

class lingkaran extends bidangDuaDimensi {
    double r;

    public lingkaran(String nama, double r) {
        super(nama);
        this.r = r;
    }

    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}