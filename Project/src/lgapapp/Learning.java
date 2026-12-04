/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lgapapp;

/**
 *
 * @author StanleyU
 */
public class Learning extends Goal implements Progress{
//Leaning inherits from goal and implements the progress interface

    protected String progress;

    public Learning(String goals, String progress){
        super(goals); //Call the parent class constructor
        this.progress = progress;
    }

    public Learning(){
    }

    @Override
    public String getProgress(){
        return progress;
    }

    @Override
    public void setProgress(String progress){
        this.progress = progress;
    }

    //how our code is outputed to the text area
    @Override
    public String getDetails(){
        return "My Goal: "+goals+"\nProgress: "+progress;
    }
}