
//SOal 6
package tugas9;

public class produk2 {
     String judul, penulis;

    public produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    void getInfoProduk(){
        
    }
}

class Komik2 extends produk2{
    int jumlah_halaman;

    public Komik2(String judul, String penulis, int jumlah_halaman) {
        super(judul, penulis);
        this.jumlah_halaman = jumlah_halaman;
    }
    
    @Override
     void getInfoProduk(){
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah halaman: " + jumlah_halaman);
    }
    
}

class Games2 extends produk2{
    double waktu_main;
     public Games2 (String judul, String penulis, double waktu_main) {
        super(judul, penulis);
        this.waktu_main = waktu_main;
    }
     
     @Override
      void getInfoProduk(){
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
         System.out.println("Waktu main: " + waktu_main + " menit");
    }
}