/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders1;

import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JAvaders1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        float vize_notu = 0;
        float final_notu = 0;
        
        System.out.print("----------------------------------\n"
                        + "      OGRENCI BILGI SISTEMI      \n"
                        + "----------------------------------\n\n");
        
        while(true){
            System.out.print("Vize Notunuzu Giriniz:\n-->");
            vize_notu = sc.nextFloat();

            if (vize_notu>100 || vize_notu < 0){
                System.out.println("Gecersiz Girdi Girdiniz.");
                continue;
            }  
            break;
        }
        while(true){
            System.out.print("Final Notunuzu Giriniz:\n-->");
            final_notu = sc.nextFloat();

            if (final_notu>100 || final_notu < 0){
                System.out.println("Gecersiz Girdi Girdiniz.");
                continue;
            }
            break;
        }
        
        float ort = (float) (vize_notu * 0.4 + final_notu * 0.6);
        String harf;
        
        if(ort>85 & ort<=100){
            harf = "AA";
        }
        else if(ort>70 & ort<=85){
            harf = "BA";
        }
        else if(ort>55 & ort<=75){
            harf = "BB";
        }
        else if(ort>35 & ort<=55){
            harf = "CB";
        }
        else{
            harf = "FF";
        }
        
        System.out.println("Ortalamaniz: "+ort+"\nHarf Notunuz: "+harf);

        
        
    }
    
}
