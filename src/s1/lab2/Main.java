package s1.lab2;

public class Main {
    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();
        InvoiceFormatter formatter = new InvoiceFormatter();

        Invoice inv1 = new Invoice("INV-1", "lina@uni.edu");
        inv1.addItem("Book", 100, 2);
        run(inv1, new DatabaseStorage(), calculator, formatter);

        Invoice inv2 = new Invoice("INV-2", "omar@uni.edu");
        inv2.addItem("Computer", 1200, 1);
        run(inv2, new FileStorage(), calculator, formatter);
    }

    private static void run(Invoice inv, InvoiceStorage storage,
                            PriceCalculator calculator, InvoiceFormatter formatter) {
        InvoiceService emailService =
                new InvoiceService(calculator, formatter, storage, new EmailSender());
        InvoiceService whatsappService =
                new InvoiceService(calculator, formatter, storage, new WhatsAppSender());

        emailService.print(inv);
        emailService.save(inv);
        System.out.println(storage.getRecords());
        emailService.send(inv);
        whatsappService.send(inv);
        System.out.printf(java.util.Locale.US, "Total: %.2f%n", emailService.total(inv));
        System.out.println("-----");
    }
}
