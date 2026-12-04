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

        File f = new File("goals.txt");
        FileWriter fw = new FileWriter(f);
        BufferedWriter bw = new BufferedWriter(fw);

        for (int i = 0; i < ourgoal.size(); i++) {
            bw.write(ourgoal.get(i).getGoals() + "\n");
            bw.write(ourgoal.get(i).getProgress() + "\n");
        }

        bw.close();
    }

    public ArrayList<Learning> load() throws IOException{

        ArrayList<Learning> ourgoal = new ArrayList<>();

        File f = new File("goals.txt");
        FileReader fr = new FileReader(f);
        BufferedReader br = new BufferedReader(fr);

        String goal = br.readLine();

        while (goal != null) {
            String progress = br.readLine();

            Learning l = new Learning(goal, progress);
            ourgoal.add(l);

            goal = br.readLine();
        }

        br.close();

        return ourgoal;
    }
}