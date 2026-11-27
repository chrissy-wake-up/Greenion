import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        System.out.println("enter project path:");
        String path = scanner.nextLine();
        Console console = new Console(path);
        String[] classes = console.run("ls -R|grep \"\\.java\"").split("\\.java(\\n)?");
        System.out.println(generateClassLinks(console,classes));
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
        Pattern generatedPattern = Pattern.compile(generateRegex(classes));
        for (String c:classes){
            String caught = null;
            try {
                caught = console.run("find . -name \""+c+"\" -exec cat {} +");
            } catch (IOException e) {throw new RuntimeException(e);}
            executeRegexAndProcess(generatedPattern,caught,(s)->{classLinks.addClassUseWithinClass(c,s);});
        }
        return classLinks;
    }

    public static String generateRegex(String[] classes){
        String ret = "(?<=^([^\"]*\"[^\"]*\")*[^\"]*)(^|\\W)(";
        ret+=classes[0];
        for (int i=1; i< classes.length; i++){
            ret+="|"+classes[i];
        }
        ret+=")\\W";
        System.out.println(ret);
        return ret;
    }
}
