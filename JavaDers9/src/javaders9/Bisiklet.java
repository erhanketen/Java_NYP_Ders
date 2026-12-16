/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaders9;

/**
 *
 * @author KETENBTVICTUS
 */
public class Bisiklet extends Tasit{
    private String vitesTürü;

    public Bisiklet(String vitesTürü, int tekerSayisi, int guc, String renk) {
        super(tekerSayisi, guc, renk);
        this.vitesTürü = vitesTürü;
    }
    
    public void kilitle(){
        System.out.println("Bisiklet kilitlendi.");
    }

    public String getVitesTürü() {
        return vitesTürü;
    }

    public void setVitesTürü(String vitesTürü) {
        this.vitesTürü = vitesTürü;
    }
    
    
    
}
