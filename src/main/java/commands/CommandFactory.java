package commands;

import java.util.HashMap;
import static utils.Utils.getCMD;

public class CommandFactory {
    public static Command creat(String input) {
        HashMap<CommandType, String> commands = getCMD(input);
        if (commands.isEmpty())
            return new ExternalPrograms(input);
        return switch (commands.entrySet().iterator().next().getKey()) {
            case exit -> new Exit();
            case type -> new Type(commands);
            case echo -> new Echo(commands);
        };
    }
}

