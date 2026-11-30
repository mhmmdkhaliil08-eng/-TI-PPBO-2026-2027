public class Ewallet extends MetodePembayaran implements Cashback{
    public Ewallet(String namaMetode){
        super("E-wallet");
    }
    @Override
    public double hitungBiayaAdmin(double jumlah){
        return 1000;
    }
    @Override
    public double hitungCashback(double jumlah){
        double cashback=5*jumlah/100;
        return Math.min(cashback, 20000);
    }
}
