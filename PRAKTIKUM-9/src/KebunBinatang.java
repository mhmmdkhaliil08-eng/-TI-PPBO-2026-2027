public class KebunBinatang {
    public static void main(String[] args){
       Hewan h1=new Kucing("milo");
       Hewan h2=new Anjing("Rex");
        h1.bersuara();
        h2.bersuara();

        Hewan[] daftarhewan={
                new Kucing("Milo"),
                new Anjing("Rex"),
                new Kucing("oyen"),
                new BebekLatihan_1("Donald"),
        };
        for(Hewan h : daftarhewan){
            h.bersuara();
        }
    }
}
