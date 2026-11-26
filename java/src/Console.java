import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;

public class Console {
    private final File directory;
    public Console(String path){
        this.directory = new File(path);
    }
    public String run(String command) throws IOException {
        BufferedReader reader = new ProcessBuilder("/bin/sh","-c",command).directory(directory).start().inputReader();
        return reader.readAllAsString();
    }
}
