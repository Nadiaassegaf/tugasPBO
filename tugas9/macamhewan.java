
//Soal No 1

package tugas9;

public class macamhewan {
    String jenis;

    public macamhewan(String jenis) {
        this.jenis = jenis;
    }
    
    void tampilJenis(){
        System.out.println( jenis);
    }
    
    void tampil(){
        
    }
    
}

class hewan_berkaki_dua extends macamhewan{

        public hewan_berkaki_dua() {
            super("- Hewan berkaki dua");
        }
        
        @Override
        void tampil(){
            System.out.println("- Hewan berkaki dua: kangguru, ayam, bebek, dll");
        }
}

class hewan_berkaki_enam extends macamhewan{

        public hewan_berkaki_enam() {
            super("- Hewan berkaki enam ");
        }
    
        @Override
        void tampil(){
            System.out.println("- Hewan berkaki enam: capung,nyamuk, kupu-kupu, dll");
        }
}

class hewan_berkaki_empat extends macamhewan{
    public hewan_berkaki_empat(){
        super("- Hewan berkaki empat");
    }
    
     @Override
    void tampil(){
        System.out.println("- Hewan berkaki empat: kucing, anjing, kuda, dll");
    }
}

    

class hewan_berkaki_delapan extends macamhewan{

        public hewan_berkaki_delapan() {
            super("- Hewan berkaki delapan");
        }
         @Override
        void tampil(){
            System.out.println("- Hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
        }
    
}