Java programming|Base price:45.0|Author:John smith
Final price: 40.50
Video Editor|Base price:80.0|Licence:Annual
Final price: 64.00
Notebook|Base price:10.0
Final price: 10.00
Headphones|Base price:100.0|Warranty Months:24
Final price: 95.00
Mouse|Base price:60.0|Warranty Months:12
Final price: 57.00
Total: 266.50

The reference type controls which methods can be accessed, while the object type determines which overridden methods run.

getAuthor() fails because it only exists in Book, not Product.

Each product uses its own calculatePrice() method because of polymorphism.

@Override tells Java a method is replacing a parent method and helps detect mistakes.

ProductService works with Electronics because Electronics extends Product, so no changes are needed.

Lab 9
extends is used when a class inherits from another class.
implements is used when a class follows the methods defined in an interface.

Invoice is not a subclass of Product because an invoice is not a product. 
Both Book and Invoice can implement Printable because they both need to display information.

Java rejects first.calculatePrice() because calculatePrice() is not defined in the Printable interface.

The loop uses polymorphism to automatically call the correct getDisplayText() method for each object.

Java gives an error because Invoice must implement the getDisplayText() method required by the Printable interface.

Customer could be added without modifying DisplayService because it implements Printable and already has the required getDisplayText() method.
