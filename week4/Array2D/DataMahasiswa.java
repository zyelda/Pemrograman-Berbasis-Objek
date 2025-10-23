package week4.Array2D;

public class DataMahasiswa {
    public static void main(String[] args) {
        String[][] data = {
            {"A001", "Budi", "85"},
            {"A001", "Budi", "90"},
            {"A002", "Siti", "78"},
            {"A002", "Siti", "82"},
            {"A003", "Andi", "88"},
            {"A003", "Andi", "80"}
        };

        String nimSebelum = "";
        String nama = "";
        int total = 0;
        int count = 0;

        for (int i = 0; i < data.length; i++) {
            String nim = data[i][0];
            String namaSekarang = data[i][1];
            int nilai = Integer.parseInt(data[i][2]);

            if (!nim.equals(nimSebelum) && i > 0) {
                double rata = (double) total / count;
                System.out.println("Rata-rata nilai " + nama + " : " + rata);
                total = 0;
                count = 0;
            }

            total += nilai;
            count++;
            nama = namaSekarang;
            nimSebelum = nim;
        }

        double rata = (double) total / count;
        System.out.println("Rata-rata nilai " + nama + " : " + rata);
    }
}
