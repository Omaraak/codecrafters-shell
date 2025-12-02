import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        int status = 0;
        while(status == 0){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if(input.equals("exit")) {
                status = 1;
                continue;
            }
            System.out.println(input + ": command not found");
        }
    }
}