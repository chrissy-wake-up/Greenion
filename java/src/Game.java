import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import static java.lang.Math.log;

public class Game {
    private final Scanner scanner;
    private final ScreenDrawer draw;
    private final ClassLinks links;
    private int playerPosition = 10;
    private int score = 5;
    public Game(ScreenDrawer draw, ClassLinks links, Scanner scanner){
        this.draw=draw;
        this.links=links;
        this.scanner=scanner;
    }
    public void start(){
        draw.eraseScreen();
        draw.goToPosition(1,1);
        draw.savePosition();
        for (int i=0; i<7; i++){
            gameRound();
        }
    }
    public void gameRound(){
        Level advance = prompt();
        draw.goToSaved();
        descend(advance.getScore(), advance.getSpeed());
        draw.savePosition();
        draw.goToPosition(1,1);
        draw.eraseLine();
        advance.write(draw);
        draw.print("\n (press enter to continue)");
        scanner.nextLine();
        draw.move(0,-1);
        draw.eraseLine();
        draw.goToPosition(1,1);
    }
    public void descend(int amount, double linesPerSecond ){
        if (amount==0||linesPerSecond==0){
            return;
        }
        for (int i=0; i<amount; i++){
            drawLine(i+score,playerPosition)  ;
            try {
                Thread.sleep((long) (1000 / linesPerSecond));
            } catch (InterruptedException _) {}
        }
        score+=amount;

    }
    public void drawLine(int line, boolean redrawLastLine){
        draw.goToStartLine();
        if (redrawLastLine){
            draw.eraseLine();
            drawLine(line-1,false);
            draw.print("\n");
        }
        draw.print(""+line+(line%10==0?"- - -":""));
    }
    public void drawLine(int line){
        drawLine(line,true);
    }
    public void drawLine(int line, int playerPos){
        drawLine(line);
        draw.goToStartLine();
        draw.move(playerPos,0);
        draw.print("\u203e@", ScreenDrawer.Color.GREEN);
    }
    public Level prompt(){
        String clas = links.getRandomClass();
        draw.goToPosition(1,1);
        draw.eraseLine();
        draw.print("name a class used in "+clas+":");
        String gotClass = scanner.nextLine();
        while (!links.doesClassUseClass(clas,gotClass)){
            draw.print(gotClass+" is not used in "+clas);
            draw.goToPosition(1,1);
            draw.eraseLine();
            draw.goToStartLine();
            draw.print("name a class used in "+clas+":");
            gotClass= scanner.nextLine();
        }
        int levelValue = calculateLevelValue(links.getTotalUse(gotClass),links.getMinTotalUsesOfUsedClass(clas),links.getMaxTotalUsesOfUsedClass(clas));
        return Level.getLevel(levelValue);
    }

    public int calculateLevelValue(double totalUseOfUsedClass, double minTotalUseInClassUsing, double maxTotalUseInClassUsing){
        return
                (int)(5*(1-(log(totalUseOfUsedClass)-log(minTotalUseInClassUsing))/(log(maxTotalUseInClassUsing)-log(minTotalUseInClassUsing))))+1;
    }

    public enum Level{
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
            draw.print(string,color,true);
        }
        public static Level getLevel(int value){
            return valueToLevel.get(value);
        }
        public int getScore(){
            return value*value*10;
        }
        public double getSpeed(){
            return value*10;
        }
    }
}
