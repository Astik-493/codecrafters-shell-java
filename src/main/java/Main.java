import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            System.out.flush();

            String input = sc.nextLine();

                if(input.contains("echo")){
             System.out.println(input.substring(5) );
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
