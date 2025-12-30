/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aiassist;
import java.io.*;
import java.util.*;

public class MemoryManager {
    private HashMap<String, String> qaMemory = new HashMap<>();
    private final String FILE_NAME = System.getProperty("user.dir") + File.separator + "memory.txt";


    public MemoryManager() {
        loadMemory();
    }

    private void loadMemory() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2)
                    qaMemory.put(parts[0].trim(), parts[1].trim());
            }
        } catch (IOException e) {
            System.out.println("Memory file not found, creating new one...");
        }
    }

    public String getAnswer(String question) {
        return qaMemory.get(question);
    }

    public void saveQA(String question, String answer) {
        qaMemory.put(question, answer);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(question + "=" + answer + "\n");
        } catch (IOException e) {
            System.out.println("Error saving learning memory!");
        }
    }
}

