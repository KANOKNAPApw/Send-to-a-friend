/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop3;

/**
 *
 * @author 2011
 */
public class Teacher extends User {
    public Teacher(String id , String name) {
        super(id, name);
    }
    
    @Override
    public String getRole() { return "Teacher";}
    
    @Override
    public String getDashboardTitle(){
        return "Teacher Dashboard";
    }
}
