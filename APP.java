package TUGAS1;

public class APP {
    public static void main (String[] args){
        bujurSangkar bs = new bujurSangkar("Persegi", 4);
        bs.info();
        System.out.println("Luas: " + bs.luas());
        System.out.println();
        lingkaran lk = new lingkaran("Lingkaran", 7);
        lk.info();
        System.out.println("Luas: " + lk.luas());
    }
}