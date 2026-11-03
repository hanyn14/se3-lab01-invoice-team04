package s1.lab2;

import java.util.List;

public interface InvoiceStorage {
    void save(Invoice invoice, double total);
    List<String> getRecords();
}
