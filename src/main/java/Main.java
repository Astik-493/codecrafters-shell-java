
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            System.out.flush();

            String input = sc.nextLine();

            if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
                continue;
            }

            if (input.startsWith("type ")) {
                String command = input.substring(5);
                if (input.equals("echo") || input.equals("type") || input.equals("exit")) 
                    System.out.println(command + " is a shell builtin");
                 else if(input.equals("invalid_command"))
                    System.out.println(command + ": not found");
                else 
                    System.out.println(command + "is /user/bin/" + command);
                continue;
            }

            if (input.equals("exit")) 
                break;
            

            if (!input.isEmpty()) 
                System.out.println(input + ": command not found");
            

        }
        sc.close();

    }
}
