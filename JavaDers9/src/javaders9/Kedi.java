/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Kedi extends Hayvan {
    private int kediyeOzel;
    
    public Kedi(String tur, int gozSayisi, int kulakSayisi, int ayakSayisi, int kediyeOzel) {
        super(tur, gozSayisi, kulakSayisi, ayakSayisi);
        this.kediyeOzel = kediyeOzel;
    }

    public void tirmala(){
        System.out.println("Kedi tirmaliyor...");
    }
    
    @Override
    public void sesCikar(){
        System.out.println("Miyav Miyav");
    }

    public int getKediyeOzel() {
        return kediyeOzel;
    }

    public void setKediyeOzel(int kediyeOzel) {
        this.kediyeOzel = kediyeOzel;
    }
    
    @Override
    public String toString() {
        String label = super.toString();
        label+="Kediye Ozel: "+this.kediyeOzel;
        return label;
    }
    
}
