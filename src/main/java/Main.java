import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            System.out.flush();

            String input = sc.nextLine();

                if(input.startsWith("echo ")){
             System.out.println(input.substring(5) );
             continue;
            }

              if(input.startsWith("type ")){
                if(input.endsWith("echo") || input.endsWith("type") || input.endsWith("exit")){
                    System.out.println(input.substring(5) + " is a shell builtin");
                } else {
                    System.out.println(input.substring(5) + ": command not found");
                }
                continue;
              }
              
             if (input.equals("exit")) {
                break; 
            }

            if (!input.isEmpty()) {
                System.out.println(input + ": command not found");
            }

        }
        sc.close();

    }
}
