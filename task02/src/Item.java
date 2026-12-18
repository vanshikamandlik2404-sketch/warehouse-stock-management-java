import java.util.Objects;

/** A stock item. The SKU is its identifier and can never change. */
public final class Item {
    private final String sku;

    public Item(String sku) {
        this.sku = requireText(sku, "sku");
    }

    public String getSku() { return sku; }

    static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is missing");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Item && sku.equals(((Item) o).sku));
    }

    @Override
    public int hashCode() { return Objects.hash(sku); }
}
