package s1.lab2;

public interface InvoiceSender {
    /** يطبع سطر الإرسال ويُرجع الرسالة دون طباعتها. */
    String send(Invoice invoice, String invoiceText);
}
