package commands;

import java.util.HashMap;

import static commands.Utils.getCMD;

public class CommandFactory {
    public static Command creat(String input) {
        HashMap<CommandType, String> commands = getCMD(input);
        if (commands.isEmpty())
            return null;
        return switch (commands.entrySet().iterator().next().getKey()) {
            case exit -> new Exit();
            case type -> new Type(commands);
            case echo -> new Echo(commands);
        };
    }
}

