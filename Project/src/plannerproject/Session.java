/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plannerproject;

/**
 *
 * @author colmm
 */
public class Session extends Planner{
    private String topic;
    private String date;
    //extends from the planner class to take subject and name
    public Session(String subject, String name, String topic, String date) {
        super(subject, name);
        this.topic = topic;
        this.date = date;
    }

    public Session() {
    }

    public String getTopic() {
        return topic;
    }

    public String getDate() {
        return date;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setDate(String date) {
        this.date = date;
    }
    @Override
    public String printDetails(){
        return super.printDetails() + "The topic is " + topic + " and the date is " + date;
    }
    
    
}
