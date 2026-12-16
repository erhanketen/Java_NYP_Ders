/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma3;
/**
 *
 * @author KETENBTVICTUS
 */
public class Session {
    public User userObj;
    public int id;
    public String username = new String();
    public String password = new String();
    public String createdAt = new String();
    public boolean isLoggedIn = false;
    
    public User getUserObj(){
        return userObj;
    }
    
    public int getId(){
        return id;
    }
    
    public String getField(String argument){
        if (argument.contains("username")){
            return username;
        }
        else if (argument.contains("password")){
            return password;
        }
        else if (argument.contains("createdAt")){
            return createdAt;
        }
        else
            throw new IllegalArgumentException("'"+argument+"'"+" isminde bir session alani bulunmuyor.");
    }
    
    public void setSession(User obj){
        this.userObj = obj;
        this.id = obj.id;
        this.username = obj.username;
        this.password = obj.password;
        this.createdAt = obj.createdAt;
    }
    
    public void setSession(String value, String field){
        if (field.contains("username"))
            username = value;
        else if (field.contains("password"))
            password = value;
        else if (field.contains("createdAt"))
            createdAt = value;
        else
            throw new IllegalArgumentException("'"+field+"'"+" isminde bir session alani bulunmuyor.");
        
    }
    
    public void clearSession(){
        id=0;
        userObj = null;
        username = null;
        password = null;
        createdAt = null;
        isLoggedIn = false;
    }
    
    
    
}
