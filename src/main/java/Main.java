import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        int status = 0;
        while(status == 0){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            System.out.println(input + ": command not found");
            status = input.equals("exit") ? 1 : 0;
            if(status == 1){
                System.exit(0);
            }
        }
    }
}
