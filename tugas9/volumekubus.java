
//Soal NO 3

package tugas9;

public class volumekubus {
    private double sisi;

    public volumekubus(double sisi) {
        this.sisi = sisi;
    }
    
    private double rumus(){
        return sisi*sisi*sisi;    
    }
    
    public double getVolume(){
        return rumus();
    }
}