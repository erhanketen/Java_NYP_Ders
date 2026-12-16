/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders7;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
//        Hero hr = new Hero();
//        hr.gold = 100;
//        hr.health = 100;
//        hr.power = 100;
//        hr.isim = "Geralt of Rivia";
//        
//        hr.avlan();
//                
//        Hero hr2 = new Hero();
//        hr.gold = 100;
//        hr.health = 100;
//        hr.power = 100;
//        hr.isim = "William";
//        
//        hr.avlan();
//        
//        Araba arc = new Araba();
//        Araba arc2 = new Araba(100,"Mercedes",10000);
//        
//        System.out.println(arc.toString());
//        System.out.println(arc2.toString());

        Ogrenci ogr = new Ogrenci("Erhan",250610063,20);
        
        ogr.setOrt(88, 93);
        
        System.out.println(ogr.getOrt());
        System.out.println(ogr.getOgrNo());
        
        ogr.isim = "Ahmet Erhan Keten";
        
        System.out.println(ogr.isim);
    }
    
}
