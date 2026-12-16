/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class Musteri {
    private String isim;
    private Adres adres;

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(String mahalle, String sehir) {
        this.adres.setMahalle(mahalle);
        this.adres.setSehir(sehir);
    }

    public Musteri(String isim, Adres adres) {
        this.isim = isim;
        this.adres = adres;
    }
    
    
    
}
