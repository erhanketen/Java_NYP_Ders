/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaalistirma4;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author KETENBTVICTUS
 */
public class JavaAlistirma4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Baslangic bakteri sayisi:");
        int baslangic = sc.nextInt();
        
        System.out.print("Sure:");
        int sure = sc.nextInt();
        
        int son = baslangic;
        
        int gecenSure=0;
        while (gecenSure<60 && (sure-gecenSure)>0){
            gecenSure += 20;
            son *= 2;
            System.out.println("Bakteri Sayisi: "+son+"\nGecen Sure: "+gecenSure);
        }
        
        if (sure-gecenSure>0)
            System.out.println("Antibiyotik uygulaniyor");
        
        while(son>100 && (sure-gecenSure)>0){
            gecenSure += 20;
            son -= son * 0.3;
            System.out.println("Bakteri Sayisi: "+son+"\nGecen Sure: "+gecenSure);
        }
        
        System.out.println("Program Sonlandi");
        System.out.println("Artis Yuzdesi = "+(son/baslangic)*100);
        
    }
    
}
