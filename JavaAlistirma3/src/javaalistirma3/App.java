/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma3;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author KETENBTVICTUS
 */
public class App {
    public static Scanner sc = new Scanner(System.in);
    public Session session = new Session();
    
    public void run(){
        while(true){
            if(session.isLoggedIn)
                homePage();
            else
                loginPage();
        }
    }
    
    public void registerUser(String username, String password, String createdAt){
        User newUser = new User(username, password, createdAt);
        newUser.save();
    }
    
    public void loginUser(String username, String password){
        User user = DataBase.pullUser(username);
        
        if (authUser(user,password)){
            System.out.println("calsiti");
            session.setSession(user);
            session.isLoggedIn = true;
        }
    }
    
    public boolean authUser(User user, String password){
        if (user == null)
            return false;
        if (user.password.contains(password)){
            return true;
        }
        else
            return false;        
    }
    
    public void loginPage(){
        while(true){
            System.out.println("==== Makale Uygulamasi ====");
            System.out.print("Menu\n"
                    + "1- Giris Yap\n"
                    + "2- Kayit Ol\n"
                    + "0- Kapat\n");
            System.out.print("-->");
            int input = sc.nextInt();
            
            if (input==0){
                System.exit(0);
            }
            else if (input==2){
                System.out.print("Kullanici Adi: ");
                String username = sc.next();
                
                System.out.print("Parola: ");
                String password = sc.next();
                
                registerUser(username,password,LocalDate.now().toString());
                
                System.out.println("Kayit olusturuldu.");
            }
            else if (input==1){
                System.out.print("Kullanici Adi: ");
                String username = sc.next();
                
                System.out.print("Parola: ");
                String password = sc.next();
                
                loginUser(username,password);
                
                if(session.isLoggedIn)
                    homePage();
                else
                    System.out.println("Giris Basarisiz");
            }
            else{
                System.out.println("Gecersiz bir girdi girdiniz. Lutfen tekrar deneyin.");
            }
            
        }
    }
    
    public void homePage(){
        while(true){
            System.out.println("Hosgeldin, "+session.getField("username"));
            System.out.print("Menu\n"
                    + "1- Hesap Bilgisi\n"
                    + "2- Makalelerim\n"
                    + "3- Tum Makaleler\n"
                    + "4- Cikis Yap\n"
                    + "0- Cikis\n");
            System.out.print("-->");
            int input = sc.nextInt();
            
            if(input == 0)
                System.exit(0);
            else if(input==1){
                account();
            }
            else if(input==2){
                myArticles();
            }
            else if (input==3){
                articles();
            }
            else if (input==4){
                logOut();
                break;
            }
            else{
                System.out.println("Yanlis bir girdi girdiniz. Lutfen tekrar deneyin.");
            }
                
        }
    }
    
    public void account(){
        User user = session.getUserObj();
        System.out.println("-------------------------------");
        System.out.print("Kullanici Adi: "+user.username+"\n"
                        + "Kayit Tarihi: "+user.createdAt+"\n");
        System.out.println("-------------------------------");
        
        System.out.print("Menu\n"
                + "1- Bilgi Guncelle\n"
                + "0- Geri\n");
        System.out.print("-->");
        int input = sc.nextInt();
        
        if(input==0)
            return;
        else if(input==1){
            System.out.print("Kullanici Adi: ");
            String username = sc.next();
                
            System.out.print("Parola: ");
            String password = sc.next();
            
            user.username = username;
            user.password = password;
            user.save();
            
            session.setSession(user);
        }
        
    }
    
    public void myArticles(){
        
    }
    
    public void articles(){
        
    }
    
    public void logOut(){
        session.clearSession();
    }
}
