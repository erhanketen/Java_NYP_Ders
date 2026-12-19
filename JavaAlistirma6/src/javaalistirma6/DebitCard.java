/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma6;

import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class DebitCard extends Card{
    private Wallet wallet;

    public DebitCard(double balance,int cardNum) {
        super(cardNum);
        this.wallet = new Wallet(balance);
    }
    
    private double correctBalance(){
        Scanner sc = new Scanner(System.in);
        
        int cardNumber;
        double balance;
        do{
            System.out.print("Card Number: ");
            cardNumber = sc.nextInt();
            
            balance = this.getBalance(cardNumber);
            
        }while ((int)balance==-1);
        
        return balance;
    }
    
    @Override
    public void pay(double amount){
        boolean stat = this.wallet.withdraw(amount);
        if (!stat){
            return;
        }
        System.out.println("Paying Process Successful");
    }
    
    @Override
    public void info(){
        System.out.println("==Debit Card==\n"
                + "Card Number: "+super.getCardNum()+"\n"
                + "Balance: "+this.correctBalance()+"\n");
    }
    
    public double getBalance(int cardNumber){
        double balance = this.wallet.getBalance(super.getCardNum(), cardNumber);
        if((int)balance==-1){
            System.out.println("Card Number didn't mach");
            return -1;
        }
        return balance;
    }
    
}
