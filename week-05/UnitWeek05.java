public class UnitWeek05 {
    static String formatUnit(String id, String label, int value) {
        return id + " | " + label + " | " + value;
    }

    static String classifyState(int value) {
        return value == 0 ? "PAUSED" : value < 10 ? "WATCH" : "READY";
    }

    static int totalState(int[] values) {
        int total = 0;
        for (int value : values) total += value;
        return total;
    }

    public static void main(String[] args) {
        System.out.println("formatUnit(U-01) -> " + formatUnit("U-01", "Aster", 12));
        System.out.println("classifyState(7) -> " + classifyState(7));
        System.out.println("totalState -> " + totalState(new int[] {12, 7, 0}));
    }
}
