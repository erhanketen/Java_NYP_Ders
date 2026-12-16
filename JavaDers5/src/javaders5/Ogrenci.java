/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders5;

/**
 *
 * @author KETENBTVICTUS
 */
public class Ogrenci {
    static int kayitliOgrenciSayisi = 0;
    
    String ogrNo;
    String ad;
    String soyad;
    String bolum;
    String dtarih;
    double not;
    
    public void bilgi(){
        System.out.println(ogrNo+"-"+ad+"-"+soyad+"-"+bolum+"-"+dtarih);
    }
    
    public double notHesapla(int vize, int genelSinav){
        double ort = vize * 0.4 + genelSinav * 0.6;
        not = ort;
        return ort;
    }
}
