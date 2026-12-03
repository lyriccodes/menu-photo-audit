import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main{
    public static void main (String args[]) throws IOException{
        List<String> rows = Files.readAllLines(Path.of("menu.csv"));

        for (int i = 1; i < rows.size(); i++) {
            String[] columns = rows.get(i).split(",", 2);
            System.out.println(columns[1]);
        }
    }
}