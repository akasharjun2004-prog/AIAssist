/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aiassist;
import java.io.*;
import java.util.*;

public class TaskManager {
    private ArrayList<String> tasks = new ArrayList<>();
     private final String TASK_FILE = System.getProperty("user.dir") + File.separator + "tasks.txt";


    public TaskManager() {
        loadTasks();
    }

    private void loadTasks() {
        try (BufferedReader br = new BufferedReader(new FileReader(TASK_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                tasks.add(line);
            }
        } catch (IOException e) {
            System.out.println("Task file missing, creating new one...");
        }
    }

    public void addTask(String task) {
        tasks.add(task);
        saveTasks();
    }

    public String getTasks() {
        if (tasks.isEmpty()) return "No tasks available!";
        StringBuilder sb = new StringBuilder("Your Tasks:\n");
        int i = 1;
        for (String task : tasks) {
            sb.append(i++).append(") ").append(task).append("\n");
        }
        return sb.toString();
    }

    public String removeTask(int index) {
        if (index <= 0 || index > tasks.size())
            return "Invalid task number!";
        tasks.remove(index - 1);
        saveTasks();
        return "Task removed!";
    }

    private void saveTasks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TASK_FILE))) {
            for (String task : tasks) {
                bw.write(task + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks!");
        }
    }
}

