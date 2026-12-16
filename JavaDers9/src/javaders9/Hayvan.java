/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Hayvan extends Canli{
    private String tur;
    private int gozSayisi;
    private int kulakSayisi;
    private int ayakSayisi;

    public Hayvan(String tur, int gozSayisi, int kulakSayisi, int ayakSayisi) {
        System.out.println("Hayvan Olusturuluyor.");
        this.tur = tur;
        this.gozSayisi = gozSayisi;
        this.kulakSayisi = kulakSayisi;
        this.ayakSayisi = ayakSayisi;
    }

    public void beslen(){
        System.out.println("Hayvan Besleniyor...");
    }
    
    public void sesCikar(){
        System.out.println("Hayvan ses cikariyor.");
    }

    @Override
    public String toString() {
        return "Hayvan{" + "tur=" + tur + ", gozSayisi=" + gozSayisi + ", kulakSayisi=" + kulakSayisi + ", ayakSayisi=" + ayakSayisi + '}';
    }
    
    
 
}
