import commands.Command;
import commands.CommandFactory;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("$ ");
            String input = sc.nextLine();
            Command command = CommandFactory.creat(input);
            command.executing();
        }
    }
}
