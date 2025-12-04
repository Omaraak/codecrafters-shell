package commands;

import java.nio.file.Path;
import java.util.HashMap;
import static utils.Utils.getExecutablePath;

public class Type implements Command {
    HashMap<CommandType, String> command;


    public Type(HashMap<CommandType, String> command) {
        this.command = command;
    }

    @Override
    public void executing() {
        String value = command.entrySet().iterator().next().getValue();
        try {
            CommandType cmd = CommandType.valueOf(value);
            System.out.println(cmd + " is a shell builtin");
        } catch (IllegalArgumentException e) {
            Path path = getExecutablePath(value);
            if (path != null) {
                System.out.println(path);
                return;
            }
            System.out.println(value + ": not found");
        }
    }
}
