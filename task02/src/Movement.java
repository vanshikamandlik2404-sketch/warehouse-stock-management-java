/** One stock movement. All fields are final, so it cannot change after creation. */
public final class Movement {
    private final String movementId;
    private final Item item;
    private final Direction direction;
    private final int quantity;   // unit: pieces (assumed)
    private final String warehouse;

    public Movement(String movementId, Item item, Direction direction, int quantity, String warehouse) {
        this.movementId = Item.requireText(movementId, "movement_id");
        if (item == null) throw new IllegalArgumentException("item is missing");
        if (direction == null) throw new IllegalArgumentException("direction is missing");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be greater than 0, got " + quantity);
        this.item = item;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = Item.requireText(warehouse, "warehouse");
    }

    /** Builds a Movement from one CSV line. Missing values are rejected, never filled in. */
    public static Movement fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length != 5) throw new IllegalArgumentException("expected 5 fields, got " + p.length);
        int quantity;
        try {
            quantity = Integer.parseInt(Item.requireText(p[3], "quantity"));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("quantity must be a whole number, got '" + p[3] + "'");
        }
        return new Movement(p[0], new Item(p[1]), Direction.fromText(p[2]), quantity, p[4]);
    }

    public String getMovementId() { return movementId; }
    public Item getItem() { return item; }
    public Direction getDirection() { return direction; }
    public int getQuantity() { return quantity; }
    public String getWarehouse() { return warehouse; }

    @Override
    public String toString() {
        return movementId + "," + item.getSku() + "," + direction.name().toLowerCase()
                + "," + quantity + "," + warehouse;
    }
}
