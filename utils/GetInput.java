package utils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GetInput {
    public static List<String> getListAsString(String day) throws IOException {
        String filePath = String.format("inputs/Day%s_input.txt", day);
        return Files.readAllLines(Path.of(filePath));
    }

    public static List<Integer> getListAsInt(String day) throws IOException {
        String filePath = String.format("inputs/Day%s_input.txt", day);
        return Files.readAllLines(Path.of(filePath)).stream().map(Integer::parseInt).toList();
    }
}
