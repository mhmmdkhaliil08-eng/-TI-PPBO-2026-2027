public class Manager extends Pengawai{
    private double tunjanganJabatan;

    public Manager(String nama, String nip, double gajiPokok, double tunjanganJabatan){
        super(nama, nip, gajiPokok);
        this.tunjanganJabatan=tunjanganJabatan;
    }
    @Override
    public double hitungGaji(){
        return gajiPokok+tunjanganJabatan;
    }
    public double getTunjanganJabatan() {
        return tunjanganJabatan;
    }
    public void tampilkanRingkasan(){
        System.out.println("Manager: "+nama);
    }
}
