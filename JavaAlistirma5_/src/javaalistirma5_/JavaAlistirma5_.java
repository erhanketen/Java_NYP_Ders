/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaalistirma5_;

import java.util.ArrayList;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaAlistirma5_ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Araba Bir Tasittir
        // Bisiklet Bir Tasittir
        ArrayList<Tasit> tasitlar = new ArrayList<>();
        
        Tasit araba = new Araba(20, 12, 4, "BMW", "Mavi");
        Tasit bisiklet = new Bisiklet(6, 2, 4, "Salcano","Kirmizi");
        
        araba.hizlan();
        //araba.driftYap();
        araba.yavasla();
        
        System.out.println(araba.toString());
        
        bisiklet.hizlan();
        //bisiklet.onKaldir();
        bisiklet.yavasla();
        
        System.out.println(bisiklet.toString());
        
        tasitlar.add(araba);
        tasitlar.add(bisiklet);
        
        for (Tasit x: tasitlar) {
            System.out.println(x.toString());
        }

    }
    
}
