public class PenggajianDemo {
    public static void main(String[] args){
        Pengawai[] daftarPengawai={
                new Manager("Budi","M001",3000,10000),
                new Staff("Siti","S001",200,500),
                new Staff("Andi","S002",200,300),
                new Direktur("Khalil","D001",200,300,10000),
        };
        double totalGaji=0;
        for(Pengawai p : daftarPengawai){
            double gaji=p.hitungGaji();
            System.out.println(p.nama+": "+ gaji);
            totalGaji +=gaji;
        }
        System.out.println("Total Gaji: "+totalGaji);
    }
}
