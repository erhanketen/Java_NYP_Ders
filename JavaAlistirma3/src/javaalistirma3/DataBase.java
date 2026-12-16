/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma3;
import java.util.ArrayList;
/**
 *
 * @author KETENBTVICTUS
 */
public class DataBase{
    public static ArrayList<Integer> idies = new ArrayList<>();
    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<String> usernames = new ArrayList<>();
    public static ArrayList<String> passwords = new ArrayList<>();
    public static ArrayList<String> createdAts = new ArrayList<>();
    
    //public static ArrayList<Article> articles = new ArrayList<>();
    
    public static void addUser(User userObj){
        idies.add(userObj.id);
        users.add(userObj);
        usernames.add(userObj.username);
        passwords.add(userObj.password);
        createdAts.add(userObj.createdAt);
    }
    
    public static void updateUser(User user){
        int idx = users.indexOf(user);
        if(user.username!=usernames.get(idx)){
            usernames.set(idx, user.username);
        }
        if (user.password!=passwords.get(idx)){
            passwords.set(idx, user.password);
        }
    }
    
    public static User pullUser(int id){
        if (!idies.contains(id))
            return null;
        
        int idx = idies.indexOf(id);
        return users.get(idx);
    }
    
    public static User pullUser(String username){
        if (!usernames.contains(username))
            return null;
        
        int idx = usernames.indexOf(username);
        return users.get(idx);
    }
    
}
