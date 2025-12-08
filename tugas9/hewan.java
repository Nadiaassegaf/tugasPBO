
//Soal No 4

package tugas9;

public class hewan {
    String nama;

    public hewan(String nama) {
        this.nama = nama;
    }
    
    void makan(){
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends hewan{
   public Kucing(String nama){
   super(nama);
   }
    
   String display(){
        return "Nama hewan: " + nama;
    }
}