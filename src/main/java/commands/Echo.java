package commands;

public class Echo implements Command {
    String input;
    public Echo(String input) {
        this.input = input;
    }
    public void executing(){
        System.out.println(input.substring(5));
    }
}
