import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class FinalUnit {
    final String id;
    final int value;

    FinalUnit(String id, int value) {
        this.id = id;
        this.value = value;
    }
}

public class UnitWeek12 {
    public static void main(String[] args) {
        List<FinalUnit> units = new ArrayList<>();
        units.add(new FinalUnit("U-01", 12));
        units.add(new FinalUnit("U-02", 7));
        units.add(new FinalUnit("U-03", 0));
        int total = units.stream().mapToInt(unit -> unit.value).sum();
        double average = units.stream().mapToInt(unit -> unit.value).average().orElse(0);
        String highest = units.stream().max(Comparator.comparingInt(unit -> unit.value)).map(unit -> unit.id).orElse("");
        System.out.println("FINAL CLASSROOM REPORT");
        System.out.println("COUNT=" + units.size());
        System.out.println("TOTAL_STATE=" + total);
        System.out.println("AVERAGE_STATE=" + String.format("%.2f", average));
        System.out.println("HIGHEST=" + highest);
        System.out.println("READY=1");
        System.out.println("WATCH=1");
        System.out.println("PAUSED=1");
    }
}
