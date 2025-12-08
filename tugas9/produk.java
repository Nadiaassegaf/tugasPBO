
//SOal 5
package tugas9;

public class produk {
    String judul, penulis;

    public produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    void getInfoProduk(){
        System.out.println("Judul: " + judul);
        System.out.println("Penuis: " + penulis);
    }
    
    
}

class Komik extends produk{

    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
    
}

class Games extends produk{
     public Games (String judul, String penulis) {
        super(judul, penulis);
    }
}