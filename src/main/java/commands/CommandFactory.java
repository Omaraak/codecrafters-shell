package commands;

public class CommandFactory {
    public static Command creat(CommandType commandType) {
        return commandType.create();
    }
}
