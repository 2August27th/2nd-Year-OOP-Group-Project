/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lgapapp;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author StanleyU
 */
public class GoalSaves {
    public void save(ArrayList<Learning> ourgoal) throws IOException{

        File f = new File("goals.txt");//saves our goals to goals.txt
        FileWriter fw = new FileWriter(f); //Overwrites goals.txt everytime the save goals button is pressed
        BufferedWriter bw = new BufferedWriter(fw);

        for (int i = 0; i < ourgoal.size(); i++) {
            bw.write(ourgoal.get(i).getGoals() + "\n");
            bw.write(ourgoal.get(i).getProgress() + "\n");
        }

        bw.close(); //stop overwriting the file after saving
    }

    public ArrayList<Learning> load() throws IOException{

        ArrayList<Learning> ourgoal = new ArrayList<>();

        File f = new File("goals.txt"); //calls the saved file
        FileReader fr = new FileReader(f); //reads saved file
        BufferedReader br = new BufferedReader(fr);

        String goal = br.readLine();

        while (goal != null) {
            String progress = br.readLine();

            Learning l = new Learning(goal, progress); //object L created out of the saved goal and progress
            ourgoal.add(l); //Adds goal to the ArrayList

            goal = br.readLine();
        }

        br.close(); //stops reading the file after it's closed

        return ourgoal; //Return the arraylist
    }
}