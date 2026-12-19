/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma5_;

/**
 *
 * @author KETENBTVICTUS
 */
public class Araba extends Tasit{
    private int horsePower;
    private int brakePower;

    public Araba(int horsePower, int brakePower, int tekersayisi, String marka, String renk) {
        super(tekersayisi, marka, renk);
        this.horsePower = horsePower;
        this.brakePower = brakePower;
    }

    @Override
    public void hizlan(){
        if (this.horsePower <= 0){
            System.out.println("Motor Bitik");
            return;
        }
        this.hiz += this.horsePower*10;
    }
    
    @Override
    public void yavasla(){
        if (this.brakePower <= 0){
            System.out.println("Frenler Erimis Gitmis");
            return;
        }
        this.hiz -= this.brakePower*10;
    }
    
    public void driftYap(){
        System.out.println("Drift Yapiliyor...");
    }
    
}
