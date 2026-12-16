/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders2;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers2 {
    
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Random rdm = new Random();
        /*
        int a = 3;
        int b = 5;
        double c = ((double)a/(double)b);

                
        String yas = "35";
        int iyas = Integer.parseInt(yas);
        double dyas = Double.parseDouble(yas);
        
        
        String metin =  a+""+b;
        
        int sayi = 312;
        int sayi2 = 6;
        
        System.out.println(sayi%sayi2); 
        */
        
        /*
        System.out.println("1-7 Arasi Sayi Girin.");
        int sayi = sc.nextInt();*/
        
        /*
        int sayi = rdm.nextInt(1,7);
        
        System.out.print("Baslangic, "+sayi+"\n");
        
        System.out.println("Eklenecek Gunu Girin: ");
        int ekle = sc.nextInt();
        
        int s = ekle%7;
        
        sayi = sayi + s;
        
        if (sayi==1) System.out.println("Pazartesi");
        else if (sayi==2) System.out.println("Sali");
        else if (sayi==3) System.out.println("Carsamba");
        else if (sayi==4) System.out.println("Persembe");
        else if (sayi==5) System.out.println("Cuma");
        else if (sayi==6) System.out.println("Cumartesi");
        else if (sayi==7) System.out.println("Pazar");*/
        
        System.out.println("---- RUSSIAN RULET ----");
        
        System.out.print("How Many Players There Will Be?? (2-4)\n-->");
        int playerCount = sc.nextInt();
        
        if (playerCount<2 || playerCount>4){
            System.out.println("There Can't Be This Much Players Cowboy.");
            System.exit(0);
        }
        
        String players[] = new String[4];
        
        for(int i=0;i<playerCount;i++){
            System.out.println("Identify Yourself Cowboy.\n"+(i+1)+". Player's Name: ");
            String name = sc.next();
            players[i] = name;
        }
        
        int bullet = rdm.nextInt(0,5);
        int count = 0;
        int q = 0;

        while(true){
            int x = 0;
            for(int i=0;i<playerCount;i++){
                if (! players[i].contentEquals("Dead")) x++;
            }
                if (x<2){
                    for(int i=0;i<playerCount;i++){
                        if (! players[i].contentEquals("Dead")){ 
                            System.out.println("The Winner is "+players[i]);
                            System.exit(0);
                        }
                    }
                }                                

            
            if (players[q].contentEquals("Dead")) q++;
            System.out.println(players[q]+"'s Turn. Good Luck Cowboy!");
            
            System.out.print("Pull The Trigger?? (y/n)\n-->");
            String trigger = sc.next();
            
            if (trigger.contentEquals("y") || trigger.contentEquals("Y")){
                System.out.println("BULLET: "+bullet+"\nCOUNT:"+count);
                if (count == bullet) {
                    System.out.println("THERE HEARD A BOOM. REST IN PEACE "+ players[q]);
                    players[q] = "Dead";
                    
                    x = 0;
                    for(int i=0;i<playerCount;i++){
                        if (! players[i].contentEquals("Dead")) x++;
                    }
                    if (x<2){
                        for(int i=0;i<playerCount;i++){
                            if (! players[i].contentEquals("Dead")){ 
                                System.out.println("The Winner is "+players[i]);
                                System.exit(0);
                            }
                        }
                    }
                    System.out.println("Reloading...");
                    bullet = rdm.nextInt(0,5);
                    count = 0;
                }
                else System.out.println("You're Safe... For Now.");
                count ++;
            }
            else if (trigger.contentEquals("n") || trigger.contentEquals("N")){
                System.out.println(players[q]+" Left The Table. Wise Decision.");
                players[q] = "Dead";
            }
            else{
                System.out.println("WHAT THE HELL ARE YOU SAYING! ITS JUST YES OR NO.");
                continue;
            }
            q++;
            if (q>(playerCount-1)) q = 0;
           
        }
        
    }
}
