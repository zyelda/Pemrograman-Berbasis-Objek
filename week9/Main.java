package week9;

public class Main {
    public static void main(String[] args) {
        MobilListrik bmw = new MobilListrik("BMW", 100, 90, 200);
        MotorListrik ducati = new MotorListrik("ducati", 95, 80, 180);

        bmw.hitungWaktuPengisian();
        bmw.hitungEnergiDibutuhkan();

        ducati.hitungWaktuPengisian();
        ducati.hitungEnergiDibutuhkan();
    }
}
