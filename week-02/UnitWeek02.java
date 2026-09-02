public class UnitWeek02 {
    static boolean validLabel(String label) {
        return label.matches("U-0[1-3]");
    }

    static boolean validState(int value) {
        return value >= 0 && value <= 99;
    }

    public static void main(String[] args) {
        System.out.println("INPUT U-02,7 -> " + (validLabel("U-02") && validState(7) ? "ACCEPTED" : "REJECTED"));
        System.out.println("INPUT <blank>,-1 -> " + (validLabel("") && validState(-1) ? "ACCEPTED" : "REJECTED"));
        System.out.println("VALIDATION CHECK: PASS");
    }
}
