/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders4;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers4 {

    /**
     * @param args the command line arguments
     */
    
    public static String kolaMakinasi(String x, String y){
        String z = "";
        if (x.equals("Sise") && y.equals("Kapak")){
            System.out.println("Kola Dolumu Yapiliyor...");
            z = "Kola Sisesi";
            System.out.println("Dolum Tamamlandi...");
        }
        else{
            System.out.println("Kapak veya Siseyi Yanlis Eklediniz...");
            z = "Dolum Yapilamadi";
        }
        
        return z;
    }
    
    public static int isPositive(int x){
        int isPoz = 0;
        
        if (x>0)
            isPoz = 1;
        else if (x<0)
            isPoz = -1;
        else
            isPoz = 0;
        
        return isPoz;
    }
    
    public static double faizHesap(double fatura, int ay){
        for(int i = 0;i<ay;i++){
            fatura += (fatura * 0.05);
        }
        return fatura;
    }
    
    public static int carp(int x, int y){
        int carpim = 0;
        for(int i = 0;i<y;i++){
            carpim += x;
        }

        return carpim;
    }
    
    public static void sort(int[] arr){
        sort(arr,-1);
    }

    public static void sort(int[] arr, int type){
        boolean agr = false;
      
        if (type != 1 && type != -1){
            throw new IllegalArgumentException("\n\nGecersiz arguman: "+"'"+type+"'"+"\n"
                    + "type: -1 icin kucukten buyuge siralama\n"
                    + "type: 1 icin buyukten kucuge siralama\n");
        }
        
        for(int i=0;i<arr.length;i++){
            for (int j=0;j<arr.length;j++){
                if (j == (arr.length -1) ){
                    break;
                }
                int first = arr[j];
                int second = arr[j+1];
                    
                if (type==1){
                    agr = first<second;
                }
                else if (type==-1){
                    agr = first>second;
                }
                
                if (agr){
                    arr[j+1] = first;
                    arr[j] = second;
                }
            }
        }
    }
    
    public static void printArray(int[] arr){
        for (int i = 0;i<arr.length;i++)
            System.out.println(i+". Eleman: "+arr[i]);
    }

    public static void main(String[] args) {
        // TODO code application logic here
        
        int[] notlar = {80,55,45,55,22,623,57,34,15,33,2};
        /*
        int min = 99999999;
        int max = -99999999;
        
        for(int i = 0;i<notlar.length;i++){
            if (notlar[i]<min){
                min = notlar[i];
            }
            if (notlar[i]>max){
                max = notlar[i];
            }
        }
        System.out.println("MIN: "+min);
        System.out.println("MAX: "+max);
        */
        
        //sort(notlar);
        //printArray(notlar);
        
        
        /*
        ArrayList<Integer> sayilar = new ArrayList<>();
        
        sayilar.add(5);
        sayilar.add(23);
        sayilar.add(11);
        sayilar.add(9);
        
            
        for(int i=0;i<sayilar.size();i++){
            System.out.println(i+". Eleman = "+sayilar.get(i));
        }
        */
        
              
    }
        
        
}
    

