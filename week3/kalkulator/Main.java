package week3.kalkulator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        kalkulator calc = new kalkulator();

        System.out.print("Masukkan angka pertama: ");
        int a = sc.nextInt();

        System.out.print("Masukkan angka kedua  : ");
        int b = sc.nextInt();

        System.out.println("\nPilih operasi:");
        System.out.println("1. Tambah");
        System.out.println("2. Kurang");
        System.out.println("3. Kali");
        System.out.println("4. Bagi");
        System.out.print("Pilihan: ");
        int pilihan = sc.nextInt();

        double hasil = 0;
        String operasi = "";

        switch (pilihan) {
            case 1:
                hasil = calc.tambah(a, b);
                operasi = "penjumlahan";
                break;
            case 2:
                hasil = calc.kurang(a, b);
                operasi = "pengurangan";
                break;
            case 3:
                hasil = calc.kali(a, b);
                operasi = "perkalian";
                break;
            case 4:
                hasil = calc.bagi(a, b);
                operasi = "pembagian";
                break;
            default:
                System.out.println("Pilihan tidak valid");
                sc.close();
                return;
        }

        calc.tampilkanHasil(operasi, hasil);
        sc.close();
    }
}
