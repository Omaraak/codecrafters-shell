package commands;

import java.util.HashMap;

public class Echo implements Command {
    HashMap<CommandType, String> command;
    public Echo(HashMap<CommandType, String> command) {
        this.command = command;
    }
    public void executing(){
        System.out.println(command.entrySet().iterator().next().getValue());
    }
}
