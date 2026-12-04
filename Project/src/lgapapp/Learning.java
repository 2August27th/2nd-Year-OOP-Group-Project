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

    protected String progress;

    public Learning(String goals, String progress){
        super(goals);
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

    @Override
    public String getDetails(){
        return "My Goal: "+goals+"\nProgress: "+progress;
    }
}