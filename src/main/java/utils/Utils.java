package utils;

import commands.CommandType;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;

public class Utils {
    public static HashMap<CommandType, String> getCMD(String input) {
        HashMap<CommandType, String> command = new HashMap<>();
        if (input.length() >= 4) {
            String commandString = input.substring(0, 4).toLowerCase();
            try {
                CommandType cmd = CommandType.valueOf(commandString);
                switch (cmd) {
                    case exit -> command.put(CommandType.exit,"");
                    case type -> command.put(CommandType.type, input.substring(5));
                    case echo -> command.put(CommandType.echo, input.substring(5));
                }
            } catch(IllegalArgumentException e) {

            }
        }
        return command;
    }

    public static Path getExecutablePath(String input) {
        String[] paths = System.getenv("PATH").split(":");
        for (String path : paths) {
            Path p = Paths.get(path + "/" + input);
            boolean isExe = Files.isExecutable(p);
            if (isExe)
                return p;
        }
            return null;
    }
}
