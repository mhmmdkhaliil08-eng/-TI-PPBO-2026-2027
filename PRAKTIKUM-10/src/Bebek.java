public class Bebek extends Hewan
    implements BisaTerbang,BisaBerenang{
    public Bebek (String nama){
        super("bebek");
    }
    @Override
    public void bersuara(){
        System.out.println(nama + ": kwek-kwek");
    }
    @Override
    public void berenang(){
        System.out.println(nama + ": berenang di kolam");
    }
    @Override
    public void terbang(){
        System.out.println(nama+" : terbang rendah");
    }
}
