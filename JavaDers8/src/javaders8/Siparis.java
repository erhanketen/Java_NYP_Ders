/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class Siparis {
    private Urun urunKalemi;
    private int urunAdedi;
    private int toplam;

    public Siparis(Urun urunKalemi, int urunAdedi) {
        this.urunKalemi = urunKalemi;
        this.urunAdedi = urunAdedi;
        this.toplam = urunKalemi.getUcret() * this.urunAdedi;
    }

    public Urun getUrunKalemi() {
        return urunKalemi;
    }

    public void setUrunKalemi(Urun urunKalemi) {
        this.urunKalemi = urunKalemi;
    }

    public int getUrunAdedi() {
        return urunAdedi;
    }

    public void setUrunAdedi(int urunAdedi) {
        this.urunAdedi = urunAdedi;
    }

    public int getToplam() {
        return toplam;
    }

    public void setToplam(int toplam) {
        this.toplam = toplam;
    }
    
    
    
}
