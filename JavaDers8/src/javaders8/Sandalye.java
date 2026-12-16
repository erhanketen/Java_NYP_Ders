/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class Sandalye {
    
    private int bacakSayisi;
    private String malzeme;
    private boolean tekerleklimi=false;
    private int kdd=0;
    private int kyd=0;

    public int getBacakSayisi() {
        return bacakSayisi;
    }

    public String getMalzeme() {
        return malzeme;
    }

    public boolean isTekerleklimi() {
        return tekerleklimi;
    }

    public int getKdd() {
        return kdd;
    }

    public int getKyd() {
        return kyd;
    }
    
    public Sandalye(int ayaksayisi, String malzeme){
        this.bacakSayisi = ayaksayisi;
        this.malzeme = malzeme;        
    }
    public Sandalye(int ayaksayisi, String malzeme, boolean tekerleklimi){
        this.bacakSayisi = ayaksayisi;
        this.malzeme = malzeme; 
        this.tekerleklimi = tekerleklimi;
    }
    
    private void spin(){
        if(this.tekerleklimi){
            System.out.println("Sandalye donuyor.");
        }
    }
    
    public void yukarıHareketEt(){
        if(this.tekerleklimi && kdd<100){
            System.out.println("Koltuk Yukari Kalkiyor.");
            this.kdd+=5;
        }
    }
    
    public void yatayHareketEt(){
        if(this.tekerleklimi && kyd < 100){
            System.out.println("Koltuk Arkaya Yatiyor.");
            this.arttirKyd();
        }
    }

    public void setKdd(int kdd) {
        this.kdd = kdd;
    }
    
    private void arttirKdd() {
        this.kdd += 5;
    }

    public void setKyd(int kyd) {
        this.kyd = kyd;
    }
    
    private void arttirKyd() {
        this.kyd += 5;
    }
    
    
    
}
