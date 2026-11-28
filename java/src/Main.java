import java.io.IOException;
import java.util.Scanner;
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

    public static void executeRegexAndProcess(Pattern pattern, String string, Consumer<String> process){
        Matcher matcher = pattern.matcher(string);
        while (matcher.find()){
            process.accept(matcher.group());
        }
    }

    public static ClassLinks generateClassLinks(Console console, String[] classes){
        //find . -name "Console.java" -exec cat {} +
        ClassLinks classLinks = new ClassLinks();
        Pattern pattern = generateClassPattern(classes);
        for (String cla :classes){
            String file = "";
            try{
                file=console.run("find . -name "+ cla +".java -exec cat {} +");
            } catch (IOException e) {throw new RuntimeException(e);}
            extractClasses(pattern,file,classLinks,cla);
        }
        return classLinks;
    }

    public static Pattern generateClassPattern(String[] classes){
        String ret = "(?<=(^|\\W))(";
        ret+=classes[0];
        for (int i=1; i< classes.length; i++){
            ret+="|"+classes[i];
        }
        ret+=")(?=\\W)";
        return Pattern.compile(ret);
    }

    public static void extractClasses(Pattern pattern, String string, ClassLinks classLinks, String classUsing){
        String[] splitten = string.split("(?<!\\\\)\"");
        for (int i=0; i<splitten.length; i+=2){
            executeRegexAndProcess(pattern,splitten[i],(s)->{classLinks.addClassUseWithinClass(classUsing,s);});
        }
    }
}
