
package aiassist;

import java.util.Scanner;

public class AIAssist {

   
    public static void main(String[] args) {
       
         Scanner sc = new Scanner(System.in);
        BotEngine bot = new BotEngine();
        //System.out.println("Working Directory: " + System.getProperty("user.dir"));


        System.out.println("Welcome! I am Mini AI 🤖");
        System.out.println("Type 'help' to know my commands!");

        while (true) {
            System.out.print("\nYou: ");
            String input = sc.nextLine().toLowerCase().trim();

            if (input.equals("exit")) {
                System.out.println("AI: Goodbye ! 😊");
                break;
            }

            String response = bot.getResponse(input);
            System.out.println("AI: " + response);
        }
        sc.close();
    }
    
}
