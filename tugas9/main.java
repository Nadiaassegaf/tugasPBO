
package tugas9;

public class main {
    public static void main(String[] args) {
        
//        Soal 1
        System.out.println("==========SOAL 1==========");
        macamhewan k2 = new hewan_berkaki_dua();
        macamhewan k6 = new hewan_berkaki_enam();
        macamhewan k4 = new hewan_berkaki_empat();
        macamhewan k8 = new hewan_berkaki_delapan();
        
        System.out.println("Macam-macam hewan: ");
        k2.tampilJenis();
        k6.tampilJenis();
        k4.tampilJenis();
        k8.tampilJenis();
        
        System.out.println("Contoh hewan: ");
        k2.tampil();
        k6.tampil();
        k4.tampil();
        k8.tampil();
        
        System.out.println("");
        
            //  Soal 2
        System.out.println("==========SOAL 2==========");
        luassegitiga l = new luassegitiga(20,40);
        System.out.println("Diketahui: ");
        System.out.println("1. Alas: " + l.a);
        System.out.println("2. Tinggi: " + l.t);
        System.out.println("Luas Segitiga tersebut: " + l.HitungLuasSegitiga());

        System.out.println("");
        
//        Soal 3
        System.out.println("==========SOAL 3==========");
         volumekubus v1 = new volumekubus(15);
        System.out.println("Volume Kubus: " + v1.getVolume());

        System.out.println("");
        
//        Soal 4
        System.out.println("==========SOAL 4==========");
        Kucing h1 = new Kucing("Blacky");
        h1.makan();
        System.out.println(h1.display());
        
        System.out.println("");
        
//        Soal 5
        System.out.println("==========SOAL 5==========");
        Komik k = new Komik("Naruto", "Masashi Kishimoto");
        System.out.println("-----Komik-----");
        k.getInfoProduk();
        
        Games g = new Games("Grand Theft Auto (GTA)", "Dan Houser");
        System.out.println("-----Games-----");
        g.getInfoProduk();
        
        
           
        System.out.println("");
        
//        Soal 6
        System.out.println("==========SOAL 6==========");
        Komik2 k1 = new Komik2("One Piece", "Eiichiro Oda", 150);
        System.out.println("-----KOMIK-----");
        k1.getInfoProduk();
        
        System.out.println("");
        
        Games2 g1 = new Games2("Red Dead Redemption 2","Rockstar Games", 50.2);
        System.out.println("-----GAMES-----");
        g1.getInfoProduk();
        
        
    }
}