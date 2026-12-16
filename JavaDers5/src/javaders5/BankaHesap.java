/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders5;

/**
 *
 * @author KETENBTVICTUS
 */
public class BankaHesap {
    static int maxYatir = 15000;
    static int maxCek = 15000;
    
    int hesapNo;
    double bakiye;
    String kullanici;
    
    public BankaHesap(int hesapNo, double bakiye, String kullanici){
        System.out.println("Hosgeldin "+kullanici);
        this.hesapNo = hesapNo;
        this.kullanici = kullanici;
        this.bakiye = bakiye;
    }
    
    public void paraCek(double miktar){
        if((bakiye-miktar)<0){
            System.out.println("Bakiye Yetersiz.");
        }
        else if (miktar>maxCek){
            System.out.println("Bir Anda Bu kadar Para Cekilemez.");
        }
        else{
            bakiye -= miktar;
            System.out.println("Para Cekme Basarili");
        }
    }
    
    public void paraYatir(double miktar){
        if (miktar>maxYatir){
            System.out.println("Bir Anda Bu kadar Para Yatirilamaz");
        }
        else{
            bakiye += miktar;
            System.out.println("Para Yatirma Basarili!");
        }
    }
    
    public void bilgi(){
        System.out.println("====HESAP BILGILERI====");
        System.out.println("Hesap No: "+hesapNo);
        System.out.println("Kullanici: "+kullanici);
        System.out.println("Bakiye: "+bakiye);
        System.out.println("========================");
    }

}
