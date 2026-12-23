package ie.atu.Lab9;

public class Invoice implements Printable {
    private final String invoiceNumber;
    private final Double total;

    public Invoice(String invoiceNumber,Double total){
        this.invoiceNumber = invoiceNumber;
        this.total = total;
    }

    @Override
    public String getDisplayText(){
        return "Invoice: " + invoiceNumber + "|Total: " + total;
    }
}
