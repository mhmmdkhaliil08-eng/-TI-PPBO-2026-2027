public class Motor extends Kendaraan implements Bisaoffroad {
    public Motor(String merek){
        super(merek);
    }
    @Override
    public double hitungBiayaSewa(int hari){
        return 100000*hari;
    }
    @Override
    public void jelajah(){
        System.out.println(merek+" Siap jelajah");
    }
}
