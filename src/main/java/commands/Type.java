package commands;

public class Type implements Command {
    String input;
    public Type(String input) {
        this.input = input;
    }

    @Override
    public void executing() {
        if (input.substring(5).contains("echo") || input.substring(5).contains("exit") || input.substring(5).contains("type"))
            System.out.println(input.substring(5) + " is a shell builtin" );
        else
            System.out.println(input.substring(5) + ": not found" );
    }
}
