import java.io.IOException;
import java.util.Scanner;
import oracle.javatools.parser.java.v2.JavaParser;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        if (args.length==0) {
            System.out.println("should add project path in arguments");
            return;
        }
        String path = args[0];
        Console console = new Console(path);
        String[] classes = console.run("ls -R|grep \"\\.java\"").split("\\.java(\\n)?");
        ClassLinks classLinks = generateClassLinks(console,classes);
        classLinks.finishSetup();
        ScreenDrawer draw = new ScreenDrawer((s)->{
            System.out.print(s);
        });
        Game game = new Game(draw,classLinks,new Scanner(System.in));
        game.start();
    }



}
