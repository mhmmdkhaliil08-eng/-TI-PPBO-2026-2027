public class Latihan_2_3 {
    public static void main(String[] args){
        BangunDatar[] daftarBangun={
                new Persegi(10,"Persegi"),
                new Lingkaran(20,"Lingkaran"),
                new PersegiPanjang(10,20,30,"Persegi panjang"),
                new Persegi(20,"Persegi"),
                new PersegiPanjang(5,10,15,"Persegi Panjang"),
                new Lingkaran(25,"Lingkaran")
        };
        double total=0;
        for (BangunDatar b : daftarBangun){
            b.tampilData();
            total+=b.hitungLuas()+b.hitungKeliling();
        }
        System.out.println("Total Semua : "+total);
    }
}
