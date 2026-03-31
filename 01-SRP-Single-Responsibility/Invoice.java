// KÖTÜ ÖRNEK - SRP İHLALİ
public class Invoice {
    private double amount;
    private String customerName;

    public Invoice(double amount, String customerName) {
        this.amount = amount;
        this.customerName = customerName;
    }

    // 1. Sorumluluk: Veri tutma (Data)
    public double getAmount() { return amount; }

    // 2. Sorumluluk: Yazdırma Mantığı (Presentation)
    public void printInvoice() {
        System.out.println("Fatura: " + customerName + " - " + amount + " TL");
    }

    // 3. Sorumluluk: Kaydetme Mantığı (Persistence)
    public void saveToFile(String fileName) {
        System.out.println("Dosyaya kaydediliyor: " + fileName);
        // Dosya yazma işlemleri...
    }
}