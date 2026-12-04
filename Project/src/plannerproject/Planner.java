/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plannerproject;

/**
 *
 * @author colmm
 */
public class Planner {
    protected String subject;
    protected String name;
    //making the variables that will be used with the other classes

    public Planner(String subject, String name) {
        this.subject = subject;
        this.name = name;
    }

    public Planner() {
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }


    public String getName(){
        return name;
    }

    public String printDetails(){//making the method to display information
        return "Study session details: "  + "student name is " + name + ", the subject is " + subject;
    }
}
