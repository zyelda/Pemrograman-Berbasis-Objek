package week3.perulangan;
import java.util.Scanner;

public class MainParkir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Parkir parkir = new Parkir();

        System.out.print("Berapa hari Anda parkir: ");
        int hari = sc.nextInt();

        for (int i = 1; i <= hari; i++) {
            System.out.print("Hari ke-" + i + " (1. Motor | 2. Mobil): ");
            int jenis = sc.nextInt();
            int biaya = parkir.hitungBiaya(jenis);
            System.out.println("Biaya hari ke-" + i + ": Rp " + biaya);
        }

        System.out.println("\nTotal biaya parkir selama " + hari + " hari: Rp " + parkir.getTotal());
        sc.close();
    }
}
