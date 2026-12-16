/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders3;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers3 {

    /**
     * @param args the command line arguments
     */
    
    public static int factorial(int x){
        int facto = 1;
        for(int i=1;i<=x;i++){
            facto *= i;
        }
        return facto;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);
        
        /*
        int sayi = rd.nextInt(1,100);
        
        int count = 0;
        
        
        while(count<10){
            System.out.print("Tahmininizi Girin: ");
            int tahmin = sc.nextInt();
            
            
            count++;
            
            if(tahmin==sayi){
                System.out.println("Dogru Tahmin. "+count+" tahminde bildiniz.");
                System.exit(0);
            }
            
            if(tahmin>sayi) System.out.println("Yanlis Tahmin. Daha kucuk sayi girin. "+(10-count)+" hakkiniz kaldi.");
            if(tahmin<sayi) System.out.println("Yanlis Tahmin. Daha buyuk sayi girin. "+(10-count)+" hakkiniz kaldi.");
            
        }
        System.out.println("Hakkiniz doldu. Sayi "+sayi+" idi.");
        */
        
        
        
    }
    
}
