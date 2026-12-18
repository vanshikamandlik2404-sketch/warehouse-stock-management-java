import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/** Applies movements and keeps one balance per SKU in each warehouse. */
public class MovementService {
    private final Map<String, Integer> balances = new TreeMap<>();   // key: "sku,warehouse"
    private final Set<String> appliedIds = new HashSet<>();

    /** Applies one movement. If it is rejected, nothing changes. */
    public void apply(Movement m) {
        if (m == null) throw new IllegalArgumentException("movement is missing");
        if (appliedIds.contains(m.getMovementId())) {
            throw new IllegalStateException("duplicate movement_id " + m.getMovementId());
        }
        String sku = m.getItem().getSku();
        int current = getBalance(sku, m.getWarehouse());
        int updated;
        if (m.getDirection() == Direction.IN) {
            updated = Math.addExact(current, m.getQuantity());
        } else {
            if (m.getQuantity() > current) {
                throw new IllegalStateException("insufficient stock: available "
                        + current + ", requested " + m.getQuantity());
            }
            updated = current - m.getQuantity();
        }
        balances.put(sku + "," + m.getWarehouse(), updated);
        appliedIds.add(m.getMovementId());
    }

    public int getBalance(String sku, String warehouse) {
        return balances.getOrDefault(sku + "," + warehouse, 0);
    }

    public Map<String, Integer> getBalances() {
        return new TreeMap<>(balances);   // a copy, so callers cannot edit stock
    }
}
