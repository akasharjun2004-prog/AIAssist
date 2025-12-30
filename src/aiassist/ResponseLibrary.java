/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aiassist;
public class ResponseLibrary {

    public static String getPredefinedResponse(String input) {
        if (input.equals("hi") || input.equals("hello") || input.equals("hey")) {
            return "Hello Akash! How can I help you?";
        }
        if (input.equals("help")) {
            return "Commands:\n"
                 + "1) add task <name>\n"
                 + "2) show tasks\n"
                 + "3) remove task <number>\n"
                 + "4) ask me anything\n"
                 + "5) time / date\n"
                 + "6) exit";
        }
        if (input.equals("how are you")) {
            return "I'm doing great! 😎";
        }
        if (input.contains("your name")) {
            return "I am Mini AI, your smart console assistant 🤖";
        }
        return null;
    }
}

