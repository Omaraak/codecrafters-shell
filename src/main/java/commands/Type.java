package commands;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;

public class Type implements Command {
    HashMap<CommandType, String> command;
    String[] paths = System.getenv("PATH").split(":");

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
            for (String path : paths) {
                Path p = Paths.get(path + "/" + value);
                boolean isEx = Files.isExecutable(p);
                if (isEx) {
                    System.out.println(p);
                    return;
                }
            }
            System.out.println(value + ": not found");
        }
    }
}
