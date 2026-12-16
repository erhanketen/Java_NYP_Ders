/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders7;

/**
 *
 * @author KETENBTVICTUS
 */
public class Ogrenci {
    public String isim;
    private int ogrNo;
    private int yas;
    private double ortalama;
    
    public Ogrenci(String isim,int ogrNo, int yas){
        this.isim = isim;
        this.ogrNo = ogrNo;
        this.yas = yas;
    }
    
    public Ogrenci(String isim,int ogrNo, int yas, double ortalama){
        this.isim = isim;
        this.ogrNo = ogrNo;
        this.yas = yas;
        this.ortalama = ortalama;
    }
    
    public void setOrt(int vize, int finall){
        this.ortalama = (vize * 0.4) + (finall * 0.6);
        System.out.println("Ortalama Guncellendi.");
    }
    
    public void setOgrNo(int ogrNo){
        this.ogrNo = ogrNo;
    }
    
    public int getOgrNo(){
        return this.ogrNo;
    }
    
    public double getOrt(){
        return this.ortalama;
    }
    
    @Override
    public String toString(){
        return "Isim: "+this.isim+"\nOgrenci Numarasi: "+this.ogrNo+"\nYas: "+this.yas+"\nOrtalama: "+this.ortalama;
    }
}
