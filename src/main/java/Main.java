import commands.Command;
import commands.CommandFactory;
import commands.CommandType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("$ ");
            String input = sc.nextLine();

            Command command = CommandFactory.creat(input);
            if(command != null)
                command.executing();
            else
                System.out.println(input + ": command not found");
        }
    }
}
