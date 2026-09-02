public class UnitWeek03 {
    static String classify(int value) {
        if (value == 0) return "PAUSED";
        if (value < 10) return "WATCH";
        return "READY";
    }

    public static void main(String[] args) {
        System.out.println("U-01 -> " + classify(12));
        System.out.println("U-02 -> " + classify(7));
        System.out.println("U-03 -> " + classify(0));
    }
}
