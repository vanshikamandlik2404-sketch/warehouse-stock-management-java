/** Stock can only move in or out. */
public enum Direction {
    IN, OUT;

    public static Direction fromText(String text) {
        String value = Item.requireText(text, "direction");
        if (value.equals("in")) return IN;
        if (value.equals("out")) return OUT;
        throw new IllegalArgumentException("direction must be 'in' or 'out', got '" + value + "'");
    }
}
