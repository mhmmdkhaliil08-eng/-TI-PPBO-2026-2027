public abstract class BangunDatar {
    protected String namaBangun;
    public BangunDatar(String namaBangun){
        this.namaBangun=namaBangun;
    }
    public abstract double hitungLuas();
    public abstract double hitungKeliling();

    public void tampilData(){
        System.out.println("Nama bangun : "+namaBangun);
        System.out.println("Luas "+namaBangun+" : "+hitungLuas());
        System.out.println("keliling "+namaBangun+" : "+hitungKeliling());
        System.out.println("=========================");
    }
}
