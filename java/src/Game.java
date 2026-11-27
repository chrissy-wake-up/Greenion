import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Game {
    private final Scanner scanner;
    private final ScreenDrawer draw;
    private final ClassLinks links;
    private int playerPosition = 0;
    public Game(ScreenDrawer draw, ClassLinks links, Scanner scanner){
        this.draw=draw;
        this.links=links;
        this.scanner=scanner;
    }
    public void start(){
        draw.goToSaved();
        prompt();
    }
    public Level prompt(){
        String clas = links.getRandomClass();
        draw.goToPosition(1,1);
        draw.print("name a class used in "+clas+":");
        String gotClass = scanner.nextLine();
        while (!links.doesClassUseClass(clas,gotClass)){
            draw.print(gotClass+" is not used in "+clas);
            draw.goToPosition(1,1);
            draw.clearLine();
            draw.print("name a class used in "+clas+":");
            gotClass= scanner.nextLine();
        }
        int levelValue = (int)(5.0* links.getMinTotalUsesOfUsedClass(clas)/links.getTotalUse(gotClass)) +1;
        return Level.getLevel(levelValue);
    }
    private enum Level{
        NOTHING("nothing", ScreenDrawer.Color.GRAY,0),
        EH("eh", ScreenDrawer.Color.GRAY,1),
        TOO_CLEVER("too clever", ScreenDrawer.Color.CYAN,2),
        SCHOOLER("schooler", ScreenDrawer.Color.BLUE,3),
        RARE("rare", ScreenDrawer.Color.YELLOW, 4),
        DEEP_CUT("deep cut", ScreenDrawer.Color.RED, 5),
        ONE_IN_A_GREENION("one in a Greenion", ScreenDrawer.Color.GREEN, 6);

        private final String string;
        private final ScreenDrawer.Color color;
        private final int value;
        private static final Map<Integer,Level> valueToLevel = new HashMap<>();
        private Level(String string, ScreenDrawer.Color color, int value){
            this.string=string;
            this.color=color;
            this.value = value;
        }
        static {
            for (Level level:values()){
                valueToLevel.put(level.value, level);
            }
        }
        public void write(ScreenDrawer draw){
            draw.print(string,color);
        }
        public static Level getLevel(int value){
            return valueToLevel.get(value);
        }
        public int getScore(){
            return value*10;
        }
    }

}
