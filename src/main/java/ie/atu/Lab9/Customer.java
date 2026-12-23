package ie.atu.Lab9;

public class Customer implements Printable{
    private final String Name;
    private final String Email;

    public Customer(String Name,String Email){
        this.Name = Name;
        this.Email = Email;
    }

    @Override
    public String getDisplayText(){
        return "Customer: " + Name + "|Email: " + Email;
    }
}
