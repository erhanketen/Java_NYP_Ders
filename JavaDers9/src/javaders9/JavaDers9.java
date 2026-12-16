/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaDers9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//        
//        Kopek kpk = new Kopek();
//        kpk.beslen();
//        kpk.havla();
//        
//        Kedi kd = new Kedi();
//        
//        kd.tirmala();
//        kd.beslen();
//        
//        Hayvan hy = new Hayvan();
//        hy.beslen();

//        Kopek kpk1 = new Kopek();
//        kpk1.solunum();
//        kpk1.beslen();
//        kpk1.havla();
//        
//        kpk1.setAyaksayisi(4);
//        
//        Kedi kd = new Kedi();
//        kd.setAyaksayisi(3);
//        
//        System.out.println("Kopek: "+kpk1.getAyaksayisi());
//        System.out.println("Kedi: "+kd.getAyaksayisi());

//        Araba arb = new Araba("Ford","Mustang",4,7200,"Siyah");
//        Bisiklet bsk = new Bisiklet("Multi",2,1200,"Mavi");
//        
//        arb.hizlan(10);
//        bsk.hizlan(10);
//        
//        System.out.println(arb.bilgiGoster());
//        System.out.println(bsk.bilgiGoster());
//        
//        arb.hizlan(10);
//        bsk.hizlan(10);
//        
//        System.out.println(arb.bilgiGoster());
//        System.out.println(bsk.bilgiGoster());
//        
//        arb.hizlan(10);
//        bsk.hizlan(10);
//        
//        System.out.println(arb.bilgiGoster());
//        System.out.println(bsk.bilgiGoster());
        
        Kopek kp = new Kopek("Kurt",2,2,4);
        
        kp.sesCikar();
        
        Kedi kd = new Kedi("Sokak Kedisi",2,2,4,102);
        
        kd.sesCikar();
        
        System.out.println(kd.toString());
        System.out.println(kp.toString());

    }
    
}
