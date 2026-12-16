/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Araba extends Tasit{
    private String marka, model;

    public Araba(String marka, String model, int tekerSayisi, int guc, String renk) {
        super(tekerSayisi, guc, renk);
        this.marka = marka;
        this.model = model;
    }
    
    @Override
    public void hizlan(int a){
        if(this.getHiz()==0){
            this.setHiz(a);
            return;
        }
        
        this.setHiz(this.getHiz()*a);
    }
    
    public void kapiAc(){
        System.out.println("Kapi acildi");
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
