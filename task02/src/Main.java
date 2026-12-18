import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {
        // 1. Read the CSV file
        List<String> lines = Files.readAllLines(Paths.get("data/practice-data.csv"));

        MovementService service = new MovementService();
        int applied = 0;
        int rejected = 0;
        String log = "movement_id,status,reason\n";

        // 2. Apply every movement (start at 1 to skip the header)
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            String id = line.split(",")[0];
            try {
                Movement movement = Movement.fromCsv(line);
                service.apply(movement);
                log = log + id + ",APPLIED,\n";
                applied++;
            } catch (Exception e) {
                log = log + id + ",REJECTED," + e.getMessage() + "\n";
                rejected++;
            }
        }

        // 3. Save the log and the final stock
        String stock = "sku,warehouse,balance\n";
        Map<String, Integer> balances = service.getBalances();
        for (String key : balances.keySet()) {
            stock = stock + key + "," + balances.get(key) + "\n";
        }
        Files.createDirectories(Paths.get("output"));
        Files.write(Paths.get("output/movement-log.csv"), log.getBytes());
        Files.write(Paths.get("output/balances.csv"), stock.getBytes());

        // 4. Tests
        System.out.println("T01 Normal input: applied=" + applied + " rejected=" + rejected);

        String missing = tryRow(service, "TEST-9001,SKU-001,in,,WH-B");
        System.out.println("T02 Missing quantity: " + missing);

        int before = service.getBalance("SKU-001", "WH-B");
        String tooMuch = tryRow(service, "TEST-9002,SKU-001,out,999,WH-B");
        int after = service.getBalance("SKU-001", "WH-B");
        System.out.println("T03 Over-withdrawal: " + tooMuch
                + " | balance before=" + before + " after=" + after);
    }

    // Tries one row and says whether it was accepted or rejected
    static String tryRow(MovementService service, String line) {
        try {
            service.apply(Movement.fromCsv(line));
            return "APPLIED";
        } catch (Exception e) {
            return "REJECTED - " + e.getMessage();
        }
    }
}
