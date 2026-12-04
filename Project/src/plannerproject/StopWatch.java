/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plannerproject;

import java.time.LocalTime;

/**
 *
 * @author colmm
 */
public class StopWatch extends Planner{
    private int hour1, hour2, min1, min2;
    private String duration;
    //extends from the planner class to take subject and name
    //I was originaly just going to use int or double for the time but i found the LocalTime methods online
    public StopWatch(String subject, String name, int hour1, int hour2, int min1, int min2) {
        super(subject, name);
        this.hour1 = hour1;
        this.hour2 = hour2;
        this.min1 = min1;
        this.min2 = min2;
        computeTiming();
    }

    public StopWatch() {
    }

    public int getHour1() {
        return hour1;
    }

    public void setHour1(int hour1) {
        this.hour1 = hour1;
        computeTiming();
    }
    
    public int getHour2() {
        return hour2;
    }

    public void setHour2(int hour2) {
        this.hour2 = hour2;
        computeTiming();
    }
    public int getMin1() {
        return min1;
    }

    public void setMin1(int min1) {
        this.min1 = min1;
        computeTiming();
    }
        public int getMin2() {
        return min2;
    }

    public void setMin2(int min2) {
        this.min2 = min2;
        computeTiming();
    }
    
    public void computeTiming(){ 
        LocalTime myTime = LocalTime.of(hour2, min2);
        LocalTime diff = myTime.minusHours(hour1).minusMinutes(min1);
        duration = diff.getHour() + " hour(s) and " + diff.getMinute() + " minute(s)";
    }//using LocalTime we can take one time from another to find the duration of study
    @Override
    public String printDetails(){
        return super.printDetails() + "The duration of the study session was:"+ duration;
    }
    
    
    
    

    

    

    
    
    
}
