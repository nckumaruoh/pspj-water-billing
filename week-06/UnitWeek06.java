public class UnitWeek06 {
    static int find(String[] ids, String target) {
        for (int index = 0; index < ids.length; index++) if (ids[index].equals(target)) return index;
        return -1;
    }

    public static void main(String[] args) {
        String[] ids = {"U-01", "U-02", "U-03"};
        String[] labels = {"Aster", "Birch", "Cedar"};
        int index = find(ids, "U-02");
        System.out.println("SEARCH=U-02");
        System.out.println("FOUND=" + labels[index]);
        System.out.println("ABSENT=" + (find(ids, "U-99") < 0 ? "NOT FOUND" : "FOUND"));
    }
}
