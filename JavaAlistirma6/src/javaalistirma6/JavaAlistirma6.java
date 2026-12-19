/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaalistirma6;

/**
 *
 * @author KETENBTVICTUS
 */
public class JavaAlistirma6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Card debit = new DebitCard(5000,1);
        Card credit = new CreditCard(12000,2);
        
               
        debit.pay(123.45);
        debit.info(); 
        
        credit.pay(123.45);
        credit.info();
        
    }
    
}
