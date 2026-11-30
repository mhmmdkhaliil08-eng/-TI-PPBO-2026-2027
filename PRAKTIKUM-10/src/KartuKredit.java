public class KartuKredit extends MetodePembayaran implements Cashback{
    public KartuKredit(String namaMetode){
        super("Kartu Kredit");
    }
    @Override
    public double hitungBiayaAdmin(double jumlah){
        return 2*jumlah/100;
    }
    @Override
    public double hitungCashback(double jumlah){
        return 1*jumlah/100;
    }
}
