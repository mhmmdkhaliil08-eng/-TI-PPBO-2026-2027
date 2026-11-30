public class RentalDemo {
    public static void main(String[] args){
        Kendaraan[] k = {
                new Mobil("Avanza"),
                new Motor("Honda"),
        };
        int hari=3;
        double total=0;
        for(Kendaraan t : k){
            double biaya=t.hitungBiayaSewa(hari);
            System.out.println(t.merek+": "+biaya);
            total+=biaya;

            if(t instanceof Bisaoffroad){
                ((Bisaoffroad)t).jelajah();
            }
        }
        System.out.println("Total Sewa "+hari+"hari: "+total);
    }
}
