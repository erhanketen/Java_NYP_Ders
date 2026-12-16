/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class Urun {
    private String isim;
    private int ucret;
    private int stok;

    public Urun(String isim, int ucret, int stok) {
        this.isim = isim;
        this.ucret = ucret;
        this.stok = stok;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public int getUcret() {
        return ucret;
    }

    public void setUcret(int ucret) {
        this.ucret = ucret;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
    
    
    
    
}
