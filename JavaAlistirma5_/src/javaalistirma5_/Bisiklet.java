/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma5_;

/**
 *
 * @author KETENBTVICTUS
 */
public class Bisiklet extends Tasit{
    private int vites;
    private int frenSayisi;

    public Bisiklet(int vites, int frenSayisi, int tekersayisi, String marka, String renk) {
        super(tekersayisi, marka, renk);
        this.vites = vites;
        this.frenSayisi = frenSayisi;
    }
    
    @Override
    public void yavasla() {
        if(frenSayisi <= 0){
            System.out.println("Firen Yok.");
            return;
        }
        this.hiz -= this.frenSayisi*2;
    }

    @Override
    public void hizlan() {
        if(this.vites <= 0){
            System.out.println("Zincir Atmis Herhalde.");
            return;
        }
        this.hiz += this.vites*2;
    }
    
    public void onKaldir(){
        System.out.println("On Kaldiriliyor....");
    }
    
}
