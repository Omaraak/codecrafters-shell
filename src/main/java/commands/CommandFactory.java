package commands;

public class CommandFactory {
    public static Command creat(String input) {
        if (input.length()>=4) {
            String command = input.substring(0, 4).toUpperCase();
            CommandType cmd = CommandType.valueOf(command);
            return switch (cmd) {
                case EXIT -> new Exit();
                case TYPE -> new Type(input);
                case ECHO -> new Echo(input);
            };
        }
        return null;
    }
}
