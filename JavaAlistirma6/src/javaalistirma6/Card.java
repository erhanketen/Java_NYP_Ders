/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma6;

/**
 *
 * @author KETENBTVICTUS
 */
abstract class Card {
    private int cardNum;
    abstract void pay(double amount);
    abstract void info();

    public Card(int cardNum){
        this.cardNum = cardNum;
    }
    
    public int getCardNum(){
        return this.cardNum;
    }
    
}
