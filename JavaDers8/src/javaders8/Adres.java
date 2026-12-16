/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class Adres {
    private String sehir;
    private String mahalle;

    public String getSehir() {
        return sehir;
    }

    public void setSehir(String sehir) {
        this.sehir = sehir;
    }

    public String getMahalle() {
        return mahalle;
    }

    public void setMahalle(String mahalle) {
        this.mahalle = mahalle;
    }

    public Adres(String sehir, String mahalle) {
        this.sehir = sehir;
        this.mahalle = mahalle;
    }
    
    
}
