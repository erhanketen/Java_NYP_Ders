/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaalistirma1;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaAlistirma1 {
    public static Scanner sc = new Scanner(System.in);
    
    public static ArrayList<String> ticketLabel = new ArrayList<>();
    public static ArrayList<Integer> ticketNumber = new ArrayList<>();
    public static ArrayList<Integer> ticketSeatNumber = new ArrayList<>();
    public static ArrayList<Integer> ticketPrices = new ArrayList<>();
    public static int ticketCounter = 1000;
    public static int ticketBoughtCounter = 0;
    public static int ticketCancelledCounter = 0;
    
    public static int[] seats = new int[40];
    
    public static void index(){
        System.out.print("1- Koltuk Durumlarini Goruntule\n"
                + "2- Bilet Satin Al\n"
                + "3- Bilet Iptal Et\n"
                + "4- Aktif Rezervasyonlari Listele\n"
                + "5- Gunluk Satis Raporu\n"
                + "6- Yan Yana Koltuk Alma\n"
                + "0- Cikis\n"
                + "-->");
    }

    public static void checkSeats(){
        int counter = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++){
                String label = "";
                int seatNumber = ((i+1)*10) + j;
                if (seats[counter] == 1){
                    label = "*";
                }
                System.out.print("["+seatNumber+"]"+label+" ");
                counter++;
            }
            System.out.print("\n");
        }
    }
    
    public static void buyTicket(){
        int price = 0;
        
        System.out.print("Almak istediginiz koltuk numarasi\n(10-57)-->");
        int input = sc.nextInt();
        
        if (input<10 || input>57){
            System.out.println("Gecersiz Koltuk Numarasi!");
            return;
        }
        
        int j = input % 10;
        int i = ((input-j)/10)-1;
                
        int idx = i*8 + j;
        
        if (seats[idx]==1){
            System.out.println("Almak istediginiz koltuk dolu.");
            return;
        }
        
        System.out.print("1- Tam: 180TL\n2- Ogrenci: 140TL\n(1/2)-->");
        int a = sc.nextInt();
        
        String label = "";
        if (a==1){
            price = 180;
            label = "Tam";
        }
        else if(a==2){
            price = 140;
            label = "Ogrenci";
        }
        else {
            System.out.println("Gecersiz Girdi!");
            return;
        }
        
        ticketCounter++; 
        ticketBoughtCounter++;
        seats[idx] = 1;
        
        ticketNumber.add(ticketCounter);
        ticketSeatNumber.add(idx);
        ticketPrices.add(price);
        
        String info = "Bilet No: "+ticketCounter+" | Koltuk: "+input+" | "+label+" | Ucret: "+price;
        ticketLabel.add(info);
        
        System.out.println("Bilet Olusturuldu!\n"+info);
                
    }
    
    public static void buyTicket(int seatNumber){
        int price = 0;
        
        int j = seatNumber % 10;
        int i = ((seatNumber-j)/10)-1;
                
        int idx = i*8 + j;
        
        System.out.print(seatNumber+" Numarali Koltuk Icin:\n1- Tam: 180TL\n2- Ogrenci: 140TL\n(1/2)-->");
        int a = sc.nextInt();
        
        String label = "";
        if (a==1){
            price = 180;
            label = "Tam";
        }
        else if(a==2){
            price = 140;
            label = "Ogrenci";
        }
        else {
            System.out.println("Gecersiz Girdi!");
            return;
        }
        
        ticketCounter++; 
        ticketBoughtCounter++;
        seats[idx] = 1;
        
        ticketNumber.add(ticketCounter);
        ticketSeatNumber.add(idx);
        ticketPrices.add(price);
        
        String info = "Bilet No: "+ticketCounter+" | Koltuk: "+seatNumber+" | "+label+" | Ucret: "+price;
        ticketLabel.add(info);
        
        System.out.println("Bilet Olusturuldu!\n"+info);
    }
    
    public static void cancelTicket(){
        System.out.print("Iptal Etmek Istediginiz Bilet No\n-->");
        int input = sc.nextInt();
        
        if (! ticketNumber.contains(input)){
            System.out.println("Boyle Bir Bilet Bulunamadi!");
            return;
        }
        
        int idx = ticketNumber.indexOf(input);
        int seatIdx = ticketSeatNumber.get(idx);
        
        ticketNumber.remove(idx);
        ticketSeatNumber.remove(idx);
        ticketLabel.remove(idx);
        ticketPrices.remove(idx);
        
        seats[seatIdx] = 0;
        
        ticketCancelledCounter++;
        
        System.out.println(input+" Numarali Biletiniz Iptal Edilmistir...");
    }
    
    public static void seeActiveTickets(){
        System.out.println("-----Aktif Biletleriniz-----");
        for (int i = 0; i < ticketLabel.size(); i++) {
            System.out.println((i+1)+"- "+ticketLabel.get(i));
        }
        System.out.println("------------------------------------------");
    }
    
    public static int emptySeats(){
        int count = 0;
        for (int i = 0; i < seats.length; i++) {
            if (seats[i]==1) continue;
            count++;
        }
        return count;
    }

    public static double getFullness(){
        double percantage = ((40-(double)emptySeats())/40)*100;
        return percantage;
    }
    
    private static int getOutCome() {
        int outcome = 0;
        for (int i = 0; i < ticketPrices.size(); i++) {
            outcome += ticketPrices.get(i);
        }
        return outcome;
    }
    
    public static void dailyRaport(){
        System.out.println("----Gunluk Rapor----");
        System.out.println("Toplam Satilan Bilet: "+ticketBoughtCounter);
        System.out.println("Toplam Iptal Edilen Bilet: "+ticketCancelledCounter);
        System.out.println("Aktif Rezervasyon: "+(ticketBoughtCounter-ticketCancelledCounter));
        System.out.println("Bos Koltuk Sayisi: "+emptySeats());
        System.out.println("Doluluk Yuzdesi: %"+ getFullness() );
        System.out.println("Net Gelir: "+ getOutCome());
    }
    
    public static void sideBySide(){
        System.out.print("Kac Kisilik Yan Yana Koltuk Alacaginizi Girin\n(max 8)-->");
        int input = sc.nextInt();
        
        if (input>8 || input <= 0){
            System.out.println("Gecersiz Bir Girdi Girdiniz!");
            return;
        }
        
        int[] seatNumbersSideBySide = new int[8];
        int maxRowCounter=0;
        for (int i = 0; i < 5; i++) {
            int rowCounter=0;
            seatNumbersSideBySide = new int[8];
            for (int j = 0; j < 8; j++) {
                int idx = i*8 + j;
                if(seats[idx]==0){
                    rowCounter++;
                    int seatNumber = ((i+1)*10) + j;
                    seatNumbersSideBySide[j] = seatNumber;
                }
            }
            if(maxRowCounter<rowCounter){
                maxRowCounter = rowCounter;
                rowCounter = 0;
            }
            if (maxRowCounter>=input) break;
        }
            
        if (!(maxRowCounter>=input)){
            System.out.println("Istediginiz Bosluk Bulunmuyor");
            return;
        }

        String label = "";
        for (int j=0;j<input;j++) {
            label += seatNumbersSideBySide[j]+", ";
        }
        label += "Numarali Koltuklar Bos.";
        System.out.println(label);
                
        System.out.print("Bu koltuklari Satin Alacak misiniz?\n(y/n)-->");
        String answer = sc.next();
                
        if (answer.contains("y")){
            for (int j=0;j<input;j++) {
                buyTicket(seatNumbersSideBySide[j]);
            }
            return;
        }
        else if (answer.contains("n")){
            System.out.println("Iptal Edildi!");
            return;
        }

    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        System.out.println("-----SINEMA OTOMASYONU-----");
        
        while (true){
            index();
            int input = sc.nextInt();
            
            if (input == 0) System.exit(0);
            else if (input == 1) checkSeats();
            else if (input == 2) buyTicket();
            else if (input == 3) cancelTicket();
            else if (input == 4) seeActiveTickets();
            else if (input == 5) dailyRaport();
            else if (input == 6) sideBySide();
            else{
                System.out.println("Yanlis Girdi Girdiniz. Lutfen Tekrar Deneyin.");
                continue;
            }      
        }
        
    }
    
}
    
