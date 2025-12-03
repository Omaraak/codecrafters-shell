package commands;

public class Type implements Command {
    @Override
    public void executing(String input) {
        if (input.substring(5).contains("echo") || input.substring(5).contains("exit") || input.substring(5).contains("type"))
            System.out.println(input.substring(5) + " is a shell builtin" );
        else
            System.out.println(input.substring(5) + ": not found" );
    }
    public void executing(){

    }
}
