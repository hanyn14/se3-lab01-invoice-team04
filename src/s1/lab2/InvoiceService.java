package s1.lab2;

/** خدمة تنسّق الخطوات؛ الاعتماديات عبر الـ constructor. */
public class InvoiceService {
    private final PriceCalculator calculator;
    private final InvoiceFormatter formatter;
    private final InvoiceStorage storage;
    private final InvoiceSender sender;

    public InvoiceService(PriceCalculator calculator, InvoiceFormatter formatter,
                          InvoiceStorage storage, InvoiceSender sender) {
        this.calculator = calculator;
        this.formatter = formatter;
        this.storage = storage;
        this.sender = sender;
    }

    public String print(Invoice invoice) {
        String text = formatter.format(invoice, calculator.calculateTotal(invoice));
        System.out.println(text);
        return text;
    }

    public void save(Invoice invoice) {
        storage.save(invoice, calculator.calculateTotal(invoice));
    }

    public String send(Invoice invoice) {
        String text = print(invoice);
        return sender.send(invoice, text);
    }

    public double total(Invoice invoice) {
        return calculator.calculateTotal(invoice);
    }
}
