
public class InvoiceFixed { 
    private double amount;
    private String customerName;

    public InvoiceFixed(double amount, String customerName){
        this.amount = amount;
        this.customerName = customerName;
    }

    public double getAmount(){ return amount; }
    public String getCustomerName(){ return customerName; }
}

class InvoicePrinter {
    public void print(InvoiceFixed invoice) { 
        System.out.println("Fatura: " + invoice.getCustomerName() + " - " + invoice.getAmount() + " TL");
    }
}

class InvoicePersistence {
    public void saveToFile(InvoiceFixed invoice, String fileName) {
        System.out.println(invoice.getCustomerName() + " faturası kaydediliyor: " + fileName);
    }
}