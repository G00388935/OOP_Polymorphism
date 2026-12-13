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