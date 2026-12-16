/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders7;

/**
 *
 * @author KETENBTVICTUS
 */
public class Araba {
    int hiz;
    String marka;
    int fiyat;
    
    public Araba(){
        
    }
    
    public Araba(int hiz,String marka,int fiyat){
        this.hiz = hiz;
        this.fiyat = fiyat;
        this.marka = marka;
    }
    
    public String toString(){
        return "Hiz: "+this.hiz+"\nMarka: "+this.marka+"\nFiyat: "+this.fiyat;
    }
    
}
