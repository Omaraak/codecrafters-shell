package commands;

public class Exit implements Command {
    public void executing(){
        System.exit(0);
    }
    public void executing(String command){

    }
}
