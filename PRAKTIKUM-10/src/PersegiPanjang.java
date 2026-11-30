public class PersegiPanjang extends BangunDatar {
    private double panjang;
    private double lebar;
    private double tinggi;


    public PersegiPanjang(double panjang,double lebar,double tinggi){
        super("Persegi Panjang");
        this.panjang=panjang;
        this.lebar=lebar;
        this.tinggi=tinggi;
    }

    @Override
    public double hitungLuas(){
        return panjang * lebar * tinggi;
    }

    @Override
    public double hitungKeliling(){
        return 2 * (panjang + lebar + tinggi);
    }
}
