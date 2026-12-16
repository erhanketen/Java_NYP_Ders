/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders5;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers5 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        /*
        Araba arac = new Araba();
        
        Random rn = new Random();
        
        
        Ogrenci ogr1 = new Ogrenci();
        ogr1.ad = "Erhan";
        ogr1.soyad = "Keten";
        ogr1.ogrNo = "250610063";
        ogr1.bolum = "Bilgisayar Muh.";
        ogr1.dtarih = "30.10.2006";
        ogr1.bilgi();
        
        Ogrenci ogr2 = new Ogrenci();
        ogr2.ad = "Cengiz";
        ogr2.soyad = "Turhan";
        ogr2.ogrNo = "250610023";
        ogr2.bolum = "Bilgisayar Muh.";
        ogr2.dtarih = "22.04.2006";
        ogr2.bilgi();
        ogr2.notHesapla(100, 100);
        
        
        
        OyunHamuru oyh1 = new OyunHamuru();
        
        oyh1.renk = "Kirmizi";
        oyh1.sekilVer("Top");
        
        System.out.println(oyh1.renk+" - "+oyh1.sekil);
        */ 
        BankaHesap hesap = new BankaHesap(1002,134505,"Erhan");
        
        hesap.bilgi();
        
    }
    
}
