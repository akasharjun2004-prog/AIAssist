
package aiassist;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BotEngine {
    private MemoryManager memory;
    private TaskManager taskManager;

    public BotEngine() {
        memory = new MemoryManager();
        taskManager = new TaskManager();
    }

    public String getResponse(String input) {

        String predefined = ResponseLibrary.getPredefinedResponse(input);
        if (predefined != null) return predefined;

        if (input.startsWith("add task ")) {
            String task = input.replace("add task ", "").trim();
            taskManager.addTask(task);
            return "Task added successfully!";
        }

        if (input.equals("show tasks")) {
            return taskManager.getTasks();
        }

        if (input.startsWith("remove task ")) {
            try {
                int taskNo = Integer.parseInt(input.replace("remove task ", "").trim());
                return taskManager.removeTask(taskNo);
            } catch (Exception e) {
                return "Please give a valid task number!";
            }
        }

        if (input.contains("time")) {
            return LocalDateTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
        }
        if (input.contains("date")) {
            return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }

        String memoryResponse = memory.getAnswer(input);
        if (memoryResponse != null) return memoryResponse;

        return learnNewResponse(input);
    }

    private String learnNewResponse(String question) {
        System.out.println("AI: I don't know this... Please teach me!");
        System.out.print("You: ");
        String answer = new java.util.Scanner(System.in).nextLine();
        memory.saveQA(question, answer);
        return "Thank you! I learned something new 😄";
    }
}
