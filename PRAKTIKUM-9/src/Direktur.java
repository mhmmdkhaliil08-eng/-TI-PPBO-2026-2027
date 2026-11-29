public class Direktur extends Manager{
    private double tunjangSaham;
    public Direktur(String nama,String nip,double gajipokok,double tunjanganJabatan,double tunjangSaham){
        super(nama,nip,gajipokok,tunjanganJabatan);
        this.tunjangSaham=tunjangSaham;
    }
    @Override
    public double hitungGaji(){
        return super.hitungGaji()+tunjangSaham;
    }
}
