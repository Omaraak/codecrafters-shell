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
        String[] original = input.split(" ");
        String[] args = Arrays.copyOfRange(original, 1, original.length);
        Path path = getExecutablePath(original[0]);
        Runtime runtime = Runtime.getRuntime();
        try{
            if (path != null) {
                runtime.exec(path.toString(), args);
            } else
                System.out.println(input + ": command not found");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
