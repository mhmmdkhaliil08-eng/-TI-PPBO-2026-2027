public class HewanDemo {
    public static void main(String[] args){
        Hewan[] d ={

                new Bebek("Donal"),
                new Elang("Garuda"),
        };
        for (Hewan m : d){
            m.bersuara();

            if(m instanceof BisaTerbang){
                BisaTerbang bt=(BisaTerbang) m;
                bt.terbang();
            }
            if(m instanceof BisaBerenang){
                BisaBerenang bb=(BisaBerenang) m;
                bb.berenang();
            }
        }
    }
}
