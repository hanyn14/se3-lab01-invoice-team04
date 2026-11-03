package s1.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DatabaseStorage implements InvoiceStorage {
    private List<String> records = new ArrayList<>();

    @Override
    public void save(Invoice invoice, double total) {
        records.add(String.format(Locale.US, "%s;%s;%.2f",
                invoice.getNumber(), invoice.getCustomerEmail(), total));
    }

    @Override
    public List<String> getRecords() { return records; }
}
