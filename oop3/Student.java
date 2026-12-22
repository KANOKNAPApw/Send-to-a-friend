/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop3;

/**
 *
 * @author 2011
 */
public class Student extends User {
    public Student(String id , String name) {
        super(id, name);
    }
    
    @Override
    public String getRole() { return "Student";}
    
    @Override
    public String getDashboardTitle(){
        return "Student Dashboard";
    }
}
