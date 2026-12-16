/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders7;

import java.util.Random;

/**
 *
 * @author KETENBTVICTUS
 */
public class Hero {
    int health;
    String isim;
    int power;
    int gold;
    
    public void avlan(){
        System.out.println(isim+" avlaniyor..");
        Random rnd = new Random();
        int temp = rnd.nextInt(0,100);
        gold += temp;
        System.out.println("Kazanilan altin: "+temp+"\nToplam Altin: "+gold);
        
        int hasar = rnd.nextInt(0,20);
        health -= hasar;
        bilgiGoster();
    }
    
    public void bilgiGoster(){
        System.out.println(this.toString());
    }
    
    @Override
    public String toString(){
        return isim+": Can:"+health+" Para:"+gold+" Guc:"+power;
    }
    
    

}
