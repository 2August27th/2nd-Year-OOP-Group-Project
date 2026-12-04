/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plannerproject;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author colmm
 */
public class PlannerUI {
    ArrayList<Planner> study = new ArrayList<>();// making the array list for the rest of the project
    private int count;
    
    public PlannerUI(){
        study = new ArrayList<>();
    }
    
    public void menu(){
        int choice = Integer.parseInt(  JOptionPane.showInputDialog(null, "Enter 1: add, 2:print")   );
        switch(choice){
            case 1:
                add();
                break;
            case 2:
                print();
                break;
            default:
                break;
        }
    }
    
    public void add(){
        int type = Integer.parseInt(  JOptionPane.showInputDialog(null, "Enter 1 to add Session, 2 to add StopWatch, 3 to add Total time, 4:search, 5:remove")  );
        if(type == 1){
            Session tempS = new Session();
            tempS.setName(JOptionPane.showInputDialog(null, "Enter Student Name"));
            tempS.setSubject( JOptionPane.showInputDialog(null, "Enter Subject") );
            tempS.setTopic( JOptionPane.showInputDialog(null, "Enter Topic"));
            tempS.setDate(JOptionPane.showInputDialog(null, "Enter Todays Date"));
            study.add(tempS);
        }else if(type == 2){
            StopWatch tempSW = new StopWatch();
            tempSW.setName(JOptionPane.showInputDialog(null, "Enter Student Name"));
            tempSW.setSubject( JOptionPane.showInputDialog(null, "Enter Subject") );
            tempSW.setHour1( Integer.parseInt(JOptionPane.showInputDialog(null, "Enter First Hour")) );
            tempSW.setHour2( Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Second Hour")) );
            tempSW.setMin1( Integer.parseInt(JOptionPane.showInputDialog(null, "Enter First Minute")) );
            tempSW.setMin2( Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Second Minute")) );
            study.add(tempSW);
        }else if(type == 3){
            TotalTime tempT = new TotalTime();
            tempT.setName(JOptionPane.showInputDialog(null, "Enter Student Name"));
            tempT.setSubject( JOptionPane.showInputDialog(null, "Enter Subject") );
            tempT.setPartDuration( Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Part Duration")));
            study.add(tempT);
        }
    }
    
    
    public void print(){
        if(study.isEmpty()){
           JOptionPane.showMessageDialog(null, "No Study plans to print"); 
        }else{
            for(int i = 0; i < study.size(); i++){
                //Employee tempE = employees[i];
                Planner tempP = study.get(i);
                if(tempP instanceof Session){
                    JOptionPane.showMessageDialog(null, "name: " +tempP.getName()+ ", subject: " +tempP.getSubject()+ " topic: "   +((Session)tempP).getTopic() + ", date:" +((Session)tempP).getDate());
                }else if(tempP instanceof StopWatch){
                    JOptionPane.showMessageDialog(null, "name: " +tempP.getName() + ", subject: " +  tempP.getSubject());
                }else if(tempP instanceof TotalTime){
                    JOptionPane.showMessageDialog(null, "name: " +tempP.getName() + ", subject: " +  tempP.getSubject() + ", duration: " + ((TotalTime)tempP).getPartDuration());
                }                
            }
        }
    }
    

    
}
