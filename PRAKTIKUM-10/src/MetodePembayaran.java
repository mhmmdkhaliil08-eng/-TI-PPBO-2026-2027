public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode){
        this.namaMetode=namaMetode;
    }
    public abstract double hitungBiayaAdmin(double jumlah);

    public void prosesPembayaran(double jumlah){
        double biayaAdmin=hitungBiayaAdmin(jumlah);
        double totalBayar=jumlah+biayaAdmin;
        System.out.println("nama metode: "+namaMetode);
        System.out.println("biaya admin: "+jumlah);
        System.out.println("biaya admin: "+biayaAdmin);
        System.out.println("total bayar: "+totalBayar);
    }
}
