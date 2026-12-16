/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaodev1;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaOdev1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        /*
        ÖDEV - 1
        
        Bir araç A şehrinden B şehrine gitmektedir. Araç belirli bir ortalama hızla ilerlemekte ve
        her 250 km'de bir 25 dakika mola vermektedir. Kullanıcıdan;
        
        A şehri ile B şehri arasındaki mesafe (km)
        Ortalama hız (km/s)
        Aracın 100 km'deki yakıt tüketimi (L)
        Yakıtın litre fiyatı (TL)
        bilgilerini alarak;

        Sürüş süresini, X/V +
        Mola sayısını, X/250 untill X<250 +
        Toplam yolculuk süresini, T(mola) + T(sürüş)+
        Harcanan yakıt miktarını, X/100 +
        Yakıt maliyetini L(yakıt) * TL(litre) + 
        hesaplayan Java programını yazınız.
        */
        
        Scanner sc = new Scanner(System.in);
        
        double mesafe;
        double hiz;
        double yakit;
        double para;
        
        double surusSuresi;
        int molaSayisi=0;
        double yolculukSuresi;
        double harcananYakit;
        double yakitMaliyeti;
        
        
        System.out.print("---- Yolculuk Hesaplama Programi ----\n\n");
        
        while(true){
            
            System.out.print("Mesafeyi Girin (km)\n-->");
            mesafe = sc.nextDouble();

            if (mesafe <= 0){ 
                System.out.println("Gecersiz Girdi Girdiniz. Lutfen Tekrar Deneyin.");
                continue;
            }
            
            System.out.print("Ortalama Hizi Girin (km/s)\n-->");
            hiz = sc.nextDouble();
            
            if (hiz <= 0){ 
                System.out.println("Gecersiz Girdi Girdiniz. Lutfen Tekrar Deneyin.");
                continue;
            }

            System.out.print("Yakit Tuketimini Girin (L/100km)\n-->");
            yakit = sc.nextDouble();
            
            if (yakit <= 0){ 
                System.out.println("Gecersiz Girdi Girdiniz. Lutfen Tekrar Deneyin.");
                continue;
            }

            System.out.print("Yakitin Litre Fiyatini Girin (TL)\n-->");
            para = sc.nextDouble();
            
            if (para <= 0){ 
                System.out.println("Gecersiz Girdi Girdiniz. Lutfen Tekrar Deneyin.");
                continue;
            }
            break;
        }
        System.out.println("Hesaplaniyor...");
        
        surusSuresi = mesafe/hiz; // Sürüş Süresi
        
        harcananYakit = mesafe/100 * yakit; // Harcanan Yakıt Miktarı 
        yakitMaliyeti = harcananYakit * para; // Yakıt Maliyeti
        
        molaSayisi = (int)(mesafe/250); // Mola Sayısı
        
        yolculukSuresi = (molaSayisi* 0.41 /*yaklaşık 25dk*/ ) + surusSuresi; // Toplam Yolculuk Süresi
        
        System.out.print("Yolculuk Analizi:\n"
                        + "Mesafe: "+mesafe+" km\n"
                        + "Ortalama Hiz: "+hiz+" km/s\n"
                        + "Surus Suresi: "+surusSuresi+" saat\n"
                        + "Mola Sayisi: "+molaSayisi+" kez\n"
                        + "Toplam Yolculuk Suresi: "+yolculukSuresi+" saat\n"
                        + "Harcanan Yakit Miktari: "+harcananYakit+" L\n"
                        + "Yakit Maliyeti: "+yakitMaliyeti+" TL\n");
        
        
    }
    
}
