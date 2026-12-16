/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Tasit {
    private int tekerSayisi, guc, hiz;
    private String renk;
    
    public Tasit(int tekerSayisi, int guc, String renk) {
        this.guc = guc;
        this.tekerSayisi = tekerSayisi;
        this.renk = renk;
    }

    public int getTekerSayisi() {
        return tekerSayisi;
    }

    public void setTekerSayisi(int tekerSayisi) {
        this.tekerSayisi = tekerSayisi;
    }

    public int getGuc() {
        return guc;
    }

    public int getHiz() {
        return hiz;
    }

    public void setHiz(int hiz) {
        this.hiz = hiz;
    }

    public void setGuc(int guc) {
        this.guc = guc;
    }

    public String getRenk() {
        return renk;
    }

    public void setRenk(String renk) {
        this.renk = renk;
    }
    
    public void hizlan(int a){
        this.hiz += a;
    }
    
    public void yavasla(int a){
        this.hiz -= a;
    }
    
    public String bilgiGoster(){
        return "Teker: "+this.tekerSayisi+" Guc: "+this.guc+" Hiz: "+this.hiz+" Renk: "+renk;
    }
    
}
