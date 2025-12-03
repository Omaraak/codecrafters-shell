import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        while(true){
            System.out.print("$ ");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            if(input.equals("exit")){
                System.exit(0);
            } else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            } else if (input.startsWith("type ")) {
                if (input.substring(5).contains("echo") || input.substring(5).contains("exit") || input.substring(5).contains("type"))
                    System.out.println(input.substring(5) + " is a shell builtin" );
                else
                    System.out.println(input.substring(5) + " invalid_command: not found" );
            } else
                System.out.println(input + ": command not found");
        }
    }
}
