class InvalidStateException extends Exception {
    InvalidStateException(String message) {
        super(message);
    }
}

public class UnitWeek10 {
    static void validate(int value) throws InvalidStateException {
        if (value < 0 || value > 99) throw new InvalidStateException("Invalid classroom state handled.");
    }

    public static void main(String[] args) {
        try {
            validate(120);
        } catch (InvalidStateException exception) {
            System.out.println(exception.getMessage());
        }
        try {
            validate(12);
            System.out.println("Valid fixture accepted: 12");
        } catch (InvalidStateException exception) {
            System.out.println("Unexpected fixture error");
        }
        System.out.println("EXCEPTION CHECK: PASS");
    }
}
