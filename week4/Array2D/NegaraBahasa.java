package week4.Array2D;

public class NegaraBahasa {
    public static void main(String[] args) {
        String[][] negaraBahasa = {
            {"Indonesia", "Bahasa Indonesia"},
            {"Jepang", "Bahasa Jepang"},
            {"Prancis", "Bahasa Prancis"},
            {"Korea Selatan", "Bahasa Korea"}
        };

        for (int i = 0; i < negaraBahasa.length; i++) {
            System.out.println("Bahasa resmi " + negaraBahasa[i][0] + " adalah " + negaraBahasa[i][1]);
        }
    }
}
