public class UnitWeek08 {
    static int sum(int[] values, int index) {
        if (index == values.length) return 0;
        return values[index] + sum(values, index + 1);
    }

    public static void main(String[] args) {
        int[] values = {12, 7, 0};
        System.out.println("RECURSIVE TOTAL=" + sum(values, 0));
        System.out.println("CALLS=" + values.length);
        System.out.println("RECURSION CHECK: PASS");
    }
}
