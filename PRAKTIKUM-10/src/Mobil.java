public class Mobil extends Kendaraan{
    public Mobil(String merek){
        super(merek);
    }
    @Override
    public double hitungBiayaSewa(int hari){
        return 300000*hari;
    }
    @Override
    public void jelajah(){
        System.out.println(merek+" gak bisa jelajah");
    }
}
