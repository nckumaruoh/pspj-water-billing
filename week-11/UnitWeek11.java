import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class UnitWeek11 {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("unit_state_snapshot.csv");
        List<String> rows = List.of(
            "id,label,state",
            "U-01,Aster,12",
            "U-02,Birch,7",
            "U-03,Cedar,0"
        );
        Files.write(file, rows);
        List<String> loaded = Files.readAllLines(file);
        System.out.println("FILE=unit_state_snapshot.csv");
        System.out.println("ROWS=" + (loaded.size() - 1));
        System.out.println("FILE CHECK: " + (loaded.size() == 4 ? "PASS" : "FAIL"));
    }
}
