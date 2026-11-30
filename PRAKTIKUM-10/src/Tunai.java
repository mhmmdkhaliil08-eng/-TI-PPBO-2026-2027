public class Tunai extends MetodePembayaran{

    public Tunai(String namaMetode){
        super("Tunai");
    }
    @Override
    public double hitungBiayaAdmin(double jumlah){
        return 0;
    }
}
