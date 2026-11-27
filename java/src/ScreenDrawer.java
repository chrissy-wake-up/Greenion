import java.util.function.Consumer;

public class ScreenDrawer {
    private static final String CSI = "\033[";
    private final Consumer<String> print;
    public static enum Color{
        RED,
        GREEN;
        public
        private Color(int bgCode, int fgCode){

        }
    }
    public ScreenDrawer(Consumer<String> print){
        this.print=print;
    }
    public void goToPosition(int x, int y){
        print.accept(CSI+x+";"+y+"H");
    }
    public void sout(String s){
        print.accept(s);
    }
    public void savePosition(){
        print.accept(CSI+"s");
    }
    public void goToSaved(){
        print.accept(CSI+"u");
    }
}
