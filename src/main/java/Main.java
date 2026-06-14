
import java.io.File;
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

                if (command.equals("echo")
                        || command.equals("type")
                        || command.equals("exit")) {

                    System.out.println(command + " is a shell builtin");
                    continue;
                }

                String pathEnv = System.getenv("PATH");
                String[] directories = pathEnv.split(File.pathSeparator);

                boolean found = false;

                for (String dir : directories) {
                    File file = new File(dir, command);

                    if (file.exists() && file.isFile() && file.canExecute()) {
                        System.out.println(command + " is " + file.getAbsolutePath());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println(command + ": not found");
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
