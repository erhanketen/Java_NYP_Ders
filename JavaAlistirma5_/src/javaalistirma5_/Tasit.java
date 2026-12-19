/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma5_;

/**
 *
 * @author KETENBTVICTUS
 */
public class Tasit {
    protected int hiz = 0;
    protected int tekersayisi;
    protected String marka;
    protected String renk;

    public Tasit() {
    }

    public Tasit(int tekersayisi, String marka, String renk) {
        this.tekersayisi = tekersayisi;
        this.marka = marka;
        this.renk = renk;
    }
    
    public void hizlan(){
        hiz += 10;
    }
    
    public void yavasla(){
        hiz -= 10;
    }
    
    @Override
    public String toString(){
        return "Hiz: "+hiz+"\n"+
                "Teker Sayisi: "+tekersayisi+"\n"+
                "Marka: "+marka+"\n"+
                "Renk: "+renk+"\n";
    }
    
    
}
