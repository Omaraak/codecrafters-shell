package commands;

public class Echo implements Command {
    @Override
    public void executing(String input) {
        System.out.println(input.substring(5));
    }
    public void executing(){
    }
}
