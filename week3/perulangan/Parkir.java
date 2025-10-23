package week3.perulangan;

public class Parkir {
    private int total = 0;

    public int hitungBiaya(int jenisKendaraan) {
        int biaya = 0;
        if (jenisKendaraan == 1) {
            biaya = 2000; // motor
        } else if (jenisKendaraan == 2) {
            biaya = 5000; // mobil
        } else {
            System.out.println("Jenis kendaraan tidak valid");
        }
        total += biaya;
        return biaya;
    }

    public int getTotal() {
        return total;
    }
}
