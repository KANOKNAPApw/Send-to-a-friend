/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop3;

/**
 *
 * @author 2011
 */
public abstract class User {
    protected String id;
    protected String name;
    
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public String getDisplayName(){
        return id + "-" + name;
    }
    
    public abstract String getRole();
    public abstract String getDashboardTitle();
    
    public String welcomeMessage(){
    return "Welcome " + getRole() + " : "
            + getDisplayName();
        
    }
}
