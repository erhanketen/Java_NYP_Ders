/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma6;

/**
 *
 * @author KETENBTVICTUS
 */
public class CreditCard extends Card{
    private double availableLimit;

    public CreditCard(double availableLimit,int cardNum) {
        super(cardNum);
        this.availableLimit = availableLimit;
    }
    
    @Override
    public void info(){
        System.out.println("==Credit Card==\n"
                + "Card Number: "+super.getCardNum()+"\n"
                + "Avaliable Limit: "+this.availableLimit+"\n");
    }
    
    @Override
    public void pay(double amount){
        if(amount>this.availableLimit || amount <= 0){
            System.out.println("Paying process cancelled.");
            return;
        }
        this.availableLimit -= amount;
        System.out.println("Successfully Paied.");
    }
}
