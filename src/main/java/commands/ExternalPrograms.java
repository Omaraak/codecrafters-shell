package commands;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

import static utils.Utils.getExecutablePath;

public class ExternalPrograms implements Command {
    private final String input;
    public ExternalPrograms(String input) {
        this.input = input;
    }

    @Override
    public void executing() {
        String[] args = input.split(" ");
        Path path = getExecutablePath(args[0]);
        try{
            if (path != null) {
                ProcessBuilder pb = new ProcessBuilder(args);
                pb.inheritIO();
                Process process = pb.start();
                process.waitFor();
                Thread.sleep(100);
            } else
                System.out.println(input + ": command not found");
        } catch (IOException | InterruptedException e) {

        }
    }
}
