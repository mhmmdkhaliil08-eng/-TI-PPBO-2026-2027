import java.util.Scanner;
public class Tugas {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nominal Belanja Anda : ");
        double nominal= sc.nextDouble();

        MetodePembayaran[] m  ={
                new Tunai("Tunai"),
                new KartuKredit("Kartu Kredit"),
                new Ewallet("E-Wallet"),
                new Ewallet("E-Wallet2"),
        };
        MetodePembayaran metodeTermurah = null;
        double totalBersihTerkecil = Double.MAX_VALUE;

        for(MetodePembayaran metode:m){
            System.out.println("====================");
            metode.prosesPembayaran(nominal);

            double cashBack=0;
            if(metode instanceof Cashback){
                cashBack = ((Cashback)metode).hitungCashback(nominal);
                System.out.println("Cashback   : "+cashBack);
            }

            double totalBersih=nominal+metode.hitungBiayaAdmin(nominal)-cashBack;
            System.out.println("Total Bersih : "+totalBersih);

            if(totalBersih<totalBersihTerkecil){
                totalBersihTerkecil=totalBersih;
                metodeTermurah=metode;
            }
        }
        System.out.println("===============================");
        if (metodeTermurah != null){
            System.out.println("Metode pembayaran termurah : "+metodeTermurah);
            System.out.println("Total Bersih Terkecil      : "+totalBersihTerkecil);
        }
    }
}
