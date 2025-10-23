package week9;

public class MotorListrik extends KendaraanListrik{
    public MotorListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian){
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
    }

    public double hitungWaktuPengisian(){
        double waktuPengisian = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;

        return (95 / 100) * (waktuPengisian * 1.05);
    }
}
