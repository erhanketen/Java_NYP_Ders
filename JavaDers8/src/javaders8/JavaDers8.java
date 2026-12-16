/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders8;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        Sandalye snd = new Sandalye(4,"ahşap",true);
        
        //COMPOSİTİON AND AGGREGATİON
        
        Adres address = new Adres("Nigde","Merkez");
        
        Musteri ms = new Musteri("ERhan",new Adres("Nigde","Merkez"));
        Musteri ms1 = new Musteri("Polat",address);
        
        ms.setAdres("Merkez","Antalya");
        
        System.out.println(ms.getIsim()+" - "+ms.getAdres().getSehir()+" - "+ms.getAdres().getMahalle());
        System.out.println(ms1.getIsim()+" - "+ms1.getAdres().getSehir()+" - "+ms1.getAdres().getMahalle());
        
        ms = null;
        
        //System.out.println(ms.getAdres()); HATA
        
        ms1 = null;
        System.out.println(address);
        */
        
        Urun urn = new Urun("Flash Bellek",250,300);
        
        Siparis spr = new Siparis(urn,1);
        Siparis spr1 = new Siparis(urn,4);
        
        System.out.println("Urun: "+spr.getUrunKalemi().getIsim()+"\nUrun Adedi: "+spr.getUrunAdedi()+"\nToplam: "+spr.getToplam());
        System.out.println("--------------------");
        System.out.println("Urun: "+spr1.getUrunKalemi().getIsim()+"\nUrun Adedi: "+spr1.getUrunAdedi()+"\nToplam: "+spr1.getToplam());
        System.out.println("--------------------");
        
        urn.setIsim("CPU");
        
        System.out.println("Urun: "+spr.getUrunKalemi().getIsim()+"\nUrun Adedi: "+spr.getUrunAdedi()+"\nToplam: "+spr.getToplam());
        System.out.println("--------------------");
        System.out.println("Urun: "+spr1.getUrunKalemi().getIsim()+"\nUrun Adedi: "+spr1.getUrunAdedi()+"\nToplam: "+spr1.getToplam());
        System.out.println("--------------------");
    }
    
}
