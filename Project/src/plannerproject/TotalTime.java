/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plannerproject;

/**
 *
 * @author colmm
 */
public class TotalTime extends Planner {
    private int partDuration;
    private int totalDuration;
    //extends from the planner class to take subject and name
    //the ai gemini was partly used in this class as I was having issues and couldn't find the answer online
    public TotalTime(String subject, String name, int partDuration) {
        super(subject, name);
        this.partDuration = partDuration;
        totalDuration();
    }

    public TotalTime() {
        
    }

    public int getPartDuration() {
        return partDuration;
    }

    public void setPartDuration(int partDuration) {
        this.partDuration = partDuration;
        totalDuration();
    }
    
    public void totalDuration(){
        totalDuration += partDuration;
    }
    public int getTotalDuration(){
        return totalDuration;
    }
    @Override
    public String printDetails(){
        return super.printDetails() + "The total duration of your study is: ";
    }
    
    
}
