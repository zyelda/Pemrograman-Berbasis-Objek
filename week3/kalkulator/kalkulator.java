package week3.kalkulator;

public class kalkulator {
    public int tambah(int a, int b) {
        return a + b;
    }

    public int kurang(int a, int b) {
        return a - b;
    }

    public int kali(int a, int b) {
        return a * b;
    }

    public double bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Pembagi tidak boleh 0");
            return 0;
        }
        return (double) a / b;
    }

    public void tampilkanHasil(String operasi, double hasil) {
        System.out.println("Hasil " + operasi + " = " + hasil);
    }
}
