/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Kopek extends Hayvan{
    private int kopekOzel;

    public Kopek(String tur, int gozSayisi, int kulakSayisi, int ayakSayisi) {
        super(tur, gozSayisi, kulakSayisi, ayakSayisi);
    }

    @Override
    public void sesCikar(){
        System.out.println("Hav Hav");
    }

    @Override
    public String toString() {
        String label = super.toString();
        label+="Kopege Ozel: "+this.kopekOzel;
        return label;
    }
    
    
    
    
}
