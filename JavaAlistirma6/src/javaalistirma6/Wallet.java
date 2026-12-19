/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma6;

/**
 *
 * @author KETENBTVICTUS
 */
public class Wallet {
    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
    }
    
    public boolean withdraw(double amount){
        if(amount<=0 || amount > this.balance  ){
            System.out.println("Paying Process Cancelled.");
            return false;
        }
        
        this.balance -= amount;
        return true;
    }

    public double getBalance(int cardNum, int cardNumEntered){
        if (cardNum == cardNumEntered){
            return balance;
        }
        return -1;
    }

}
