package ie.atu.Lab9;

import java.util.ArrayList;

public class Main {
    public static void main(String[]args){
        ArrayList<Printable>items = new ArrayList<>();
        items.add(new Book("Java Programming",45.00,"John smith"));
        items.add(new Invoice("INV-1001",75.00));
        items.add(new Book("OOP Explained",30.00,"Jane Murphy"));
        items.add(new Customer("Alex Murphy","alex@example.com"));

        DisplayService service = new DisplayService();
        service.displayAll(items);
    }
}
