package week3.percabangan;

public class GradeCalculator {
    public String tentukanGrade(int nilai) {
        if (nilai >= 90 && nilai <= 100) return "A";
        if (nilai >= 80) return "B";
        if (nilai >= 70) return "C";
        if (nilai >= 60) return "D";
        if (nilai >= 0) return "E";
        return "Nilai tidak valid";
    }

    public String keterangan(String grade) {
        switch (grade) {
            case "A": return "LULUS (Sangat Baik)";
            case "B": return "LULUS (Baik)";
            case "C": return "LULUS (Cukup)";
            case "D": return "TIDAK LULUS (Kurang)";
            case "E": return "TIDAK LULUS (Sangat Kurang)";
            default: return "Error: Grade tidak dikenali";
        }
    }
}
