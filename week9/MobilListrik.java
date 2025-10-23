package week9;

public class MobilListrik extends KendaraanListrik{
    public MobilListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian){
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
    }

    @Override
    public double hitungWaktuPengisian(){
        double waktuPengisian = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;

        return (90 / 100) * (waktuPengisian * 1.1);
    }
}
