/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaalistirma3;

/**
 *
 * @author KETENBTVICTUS
 */
public class User {
    int id;
    String username = new String();
    String password = new String();
    String createdAt = new String();
    
    static int idCounter = 0;
    
    public User(String username, String password, String createdAt){
        idCounter ++;
        this.id = idCounter;
        this.username = username;
        this.password = password;
        this.createdAt = createdAt;
    }
    
    public void save(){
        User user = DataBase.pullUser(this.id);
        if(user == null){
            DataBase.addUser(this);
        }
        else{
            DataBase.updateUser(this);
        }
    }

}
