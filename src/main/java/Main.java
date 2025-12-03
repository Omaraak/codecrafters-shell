import commands.Command;
import commands.CommandFactory;
import commands.CommandType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        while(true){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if(input.startsWith("exit")){
                Command command = CommandFactory.creat(CommandType.EXIT);
                command.executing();
            } else if (input.startsWith("type")) {
                Command command = CommandFactory.creat(CommandType.TYPE);
                command.executing(input);
            } else if (input.startsWith("echo")) {
                Command command = CommandFactory.creat(CommandType.ECHO);
                command.executing(input);
            }else
                System.out.println(input + ": command not found");
        }
    }
}
