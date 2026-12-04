/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lgapapp;

/**
 *
 * @author StanleyU
 */

//goal is our parent class that stores goals

public class Goal{
    protected String goals; //protected String goals can be accessed by the child class

    public Goal(String goals){
        this.goals = goals;
    }

    public Goal(){
    }

    public String getGoals(){
        return goals;
    }

    public void setGoals(String goals){
        this.goals = goals;
    }

    public String getDetails(){
        return goals;
    }

}
