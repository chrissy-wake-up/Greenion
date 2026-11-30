import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassLinksFiller {
    private Console console;
    private ClassLinks links;
    private Set<String> classes;

    private static final Pattern regexFindImports = Pattern.compile("/(?<=;|^)(?:\\s*)import (?:\\w|\\.)*\\.(\\w+);/gs",Pattern.DOTALL|Pattern.MULTILINE);
    public static Pattern generateClassPattern(Set<String> classes, Collection<String> additionalClasses){
        String ret = "(?<=(^|\\W))(";
        boolean started = false;
        for (String cla:classes){
            ret+=(started?"|":"")+cla;
            started=true;
        }
        for (String cla:additionalClasses){
            ret+=(started?"|":"")+cla;
            started=true;
        }
        ret+=")(?=\\W)";
        return Pattern.compile(ret);
    }

    private ClassLinks generateClassLinks(){
        //find . -name "Console.java" -exec cat {} +
        for (String cla :classes){
            Pattern pattern = generateClassPattern(classes,Set.of());

            String file = "";
            try{
                file=console.run("find . -name "+ cla +".java -exec cat {} +");
            } catch (IOException e) {throw new RuntimeException(e);}
            extractClasses(pattern,file,cla);
        }
        return links;
    }
    public void extractClasses(Pattern pattern, String string, String classUsing){
        String[] splitten = takeOutQuoted(string);
        for (int i=0; i<splitten.length; i+=2){
            executeRegexAndProcess(pattern,splitten[i],(s)->{links.addClassUseWithinClass(classUsing,s);});
        }
    }
    private static String[] takeOutQuoted(String string){
        return string.replaceAll("\\/\\/[^\\n]*\\n","")
                .split("(?<!\\\\)\"");
    }
    private static List<String> getImports(String string){
        String[] splitten = takeOutQuoted(string);

    }

    private

    public static void executeRegexAndProcess(Pattern pattern, String string, Consumer<String> process){
        Matcher matcher = pattern.matcher(string);
        while (matcher.find()){
            process.accept(matcher.group());
        }
    }

}
