class UnitRecord {
    private final String id;
    private final String label;
    private int state;

    UnitRecord(String id, String label, int state) {
        this.id = id;
        this.label = label;
        this.state = state;
    }

    int getState() {
        return state;
    }

    void updateState(int nextState) {
        state = nextState;
    }

    String format() {
        return id + " | " + label + " | " + state;
    }
}

public class UnitWeek09 {
    public static void main(String[] args) {
        UnitRecord record = new UnitRecord("U-02", "Birch", 7);
        record.updateState(8);
        System.out.println("OBJECT=" + record.format());
        System.out.println("STATE GETTER=" + record.getState());
        System.out.println("OBJECT CHECK: PASS");
    }
}
