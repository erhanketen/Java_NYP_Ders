/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaalistirma2;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author KETENBTVICTUS
 */

public class JavaAlistirma2 {
    
    public static int reverse(int x){
        ArrayList<Integer> index = new ArrayList<>();
        
        while (x>10){
            index.add(x % 10);
            x = (int) x / 10;
        }
        
        index.add(x);
        
        int reversed = 0;
        int lenght = index.size();
        
        for (int i = 0; i < lenght; i++) {
            int bit = index.get(i);
            bit *= Math.pow(10,lenght - (i+1));
            reversed += bit;
        }
        
        return reversed;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Tersi Alinacak Sayi:");
        int sayi = sc.nextInt();
        
        int reversed = reverse(sayi);
        
        System.out.println("TERS CEVRILMIS HALI: "+reversed);

    }
    
}
