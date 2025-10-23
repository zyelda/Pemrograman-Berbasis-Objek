package week3.percabangan;
import java.util.Scanner;

public class MainGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GradeCalculator calc = new GradeCalculator();

        System.out.print("Masukkan nilai (0 - 100): ");
        int nilai = input.nextInt();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Error: Nilai di luar jangkauan");
            input.close();
            return;
        }

        String grade = calc.tentukanGrade(nilai);
        String hasil = calc.keterangan(grade);

        System.out.println("Nilai: " + nilai);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + hasil);

        input.close();
    }
}
