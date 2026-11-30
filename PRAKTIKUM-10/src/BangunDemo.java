public class BangunDemo {
    public static void main(String[] args){
        BangunDatar[] b = {
                new Persegi(5),
                new PersegiPanjang(6, 5, 4),
        };
        for (BangunDatar m : b ){
            m.tampilData();
        }
    }
}
