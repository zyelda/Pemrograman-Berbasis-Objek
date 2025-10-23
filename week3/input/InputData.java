package week3.input;

import java.util.Scanner;

public class InputData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama Lengkap : ");
        String nama = sc.nextLine();

        System.out.print("Alamat       : ");
        String alamat = sc.nextLine();

        System.out.print("Umur         : ");
        int umur = sc.nextInt();
        sc.nextLine(); // membersihkan buffer

        System.out.print("Jurusan      : ");
        String jurusan = sc.nextLine();

        System.out.print("Hobi         : ");
        String hobi = sc.nextLine();

        System.out.println("\n=== Data Diri ===");
        System.out.println("Nama Lengkap : " + nama);
        System.out.println("Alamat       : " + alamat);
        System.out.println("Umur         : " + umur);
        System.out.println("Jurusan      : " + jurusan);
        System.out.println("Hobi         : " + hobi);

        sc.close();
    }
}
