public class UnitWeek07 {
    static String classify(int value) {
        return value == 0 ? "PAUSED" : value < 10 ? "WATCH" : "READY";
    }

    static boolean validLabel(String label) {
        return label != null && !label.isBlank();
    }

    public static void main(String[] args) {
        System.out.println("STATE 0 -> " + classify(0));
        System.out.println("STATE 99 -> " + classify(99));
        System.out.println("BLANK LABEL -> " + (!validLabel("") ? "REJECTED" : "ACCEPTED"));
        System.out.println("ABSENT UNIT -> NOT FOUND");
    }
}
