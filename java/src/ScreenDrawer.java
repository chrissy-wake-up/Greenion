import java.util.function.Consumer;

public class ScreenDrawer {
    private static final String CSI = "\033[";
    private final Consumer<String> print;
    public static enum Color{
        RED(31),
        GREEN(92),
        YELLOW(33),
        BLUE(34),
        CYAN(36),
        GRAY(90),
        WHITE(97);
        public final String code;
        private Color(int codeNumber){
            code = CSI+codeNumber+"m";
        }
    }
    public ScreenDrawer(Consumer<String> print){
        this.print=print;
    }
    public void goToPosition(int x, int y){
        print.accept(CSI+y+";"+x+"H");
    }
    public void goToStartLine(){
        print.accept("\r");
    }
    public void eraseLine(){
        print.accept(CSI+"2K");
    }
    public void eraseScreen(){
        print.accept(CSI+"2J");
    }
    public void move(int x, int y){
        String xMovement = "";
        if (x!=0){
            xMovement=CSI+Math.abs(x)+(x>0?"C":"D");
        }
        String yMovement = "";
        if (y!=0){
            yMovement=CSI+Math.abs(y)+(y>0?"B":"A");
        }
        print.accept(xMovement+yMovement);
    }
    public void print(String s){
        print(s,Color.WHITE);
    }
    public void print(String s, Color color){
        print.accept(color.code+s);
    }
    public void print(String x, Color color, boolean isBold){
        String pre=isBold?CSI+"1m":"",suf=isBold?CSI+"22m":"";
        print(pre+x+suf,color);
    }
    public void savePosition(){
        print.accept(CSI+"s");
    }
    public void goToSaved(){
        print.accept(CSI+"u");
    }
}
