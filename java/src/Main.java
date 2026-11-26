import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        System.out.println("enter project path:");
        String path = scanner.nextLine();
        Console console = new Console(path);
        String[] classes = console.run("ls -R|grep \"\\.java\"").split(".java(\\n)?");
    }
}
