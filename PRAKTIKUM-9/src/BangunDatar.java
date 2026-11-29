public class BangunDatar {
    protected String namaBangun;
    public BangunDatar(String namaBangun){
        this.namaBangun=namaBangun;
    }
    public double hitungLuas() {
        return 0;
    }
    public double hitungKeliling(){
        return 0;
    }
    public void tampilData(){
        System.out.println("Nama bangun : "+namaBangun);
        System.out.println("Luas "+namaBangun+" : "+hitungLuas());
        System.out.println("keliling "+namaBangun+" : "+hitungKeliling());
        System.out.println("=========================");
    }

}
    class Lingkaran extends BangunDatar {
        private double radius;
        public Lingkaran(double radius,String nama) {
            super(nama);
            this.radius = radius;
        }

        @Override
        public double hitungLuas() {
            return Math.PI * radius * radius;
        }
        @Override
        public double hitungKeliling(){
            return 2 * Math.PI* radius;
        }
    }

    class Persegi extends BangunDatar {
        private double sisi;


        public Persegi(double sisi,String nama) {
            super(nama);
            this.sisi = sisi;
        }

        @Override
        public double hitungLuas() {
            return sisi * sisi;
        }

        @Override
        public double hitungKeliling(){
            return 4 * sisi;
        }
    }

    class PersegiPanjang extends BangunDatar{
        private double panjang;
        private double lebar;
        private double tinggi;


        public PersegiPanjang(double panjang,double lebar,double tinggi,String nama){
            super(nama);
            this.panjang=panjang;
            this.lebar=lebar;
            this.tinggi=tinggi;
        }

        @Override
        public double hitungLuas(){
            return panjang * lebar * tinggi;
        }

        @Override
        public double hitungKeliling(){
            return 2 * (panjang + lebar + tinggi);
        }
    }



