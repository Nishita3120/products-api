# Architecture Notes

## Layer audit

A - Pass. ProductController does not use a repository. It only calls ProductService.
B - Pass. ProductService does not use ResponseEntity, HttpStatus or any other HTTP class.
C - Pass. Each ProductController method only calls one ProductService method and has no business rules.
D - Pass. ProductService throws ProductNotFoundException, and GlobalExceptionHandler turns it into a 404.
E - Pass. ProductService depends on the ProductRepository interface, not on InMemoryProductRepository.
F - Pass. Constructor injection is used everywhere, with no @Autowired fields and no "new ProductService" in src/main/java.
G - Pass. ProductController and ProductService have only one final field each, so no request data is stored in them.

## Architecture rationale

### 1. The architecture
The application uses three layers. ProductController handles HTTP requests only, ProductService holds the business logic, and InMemoryProductRepository stores the data behind the ProductRepository interface.

### 2. Why I chose it
ProductService depends on the ProductRepository interface and not on a concrete class, so coupling between the business logic and the storage is low. Cohesion is high because each class has one job. For example, only GlobalExceptionHandler turns a missing product into a 404.

### 3. The evidence
The class diagram (docs/diagrams/class-diagram.png) shows ProductService pointing to the interface. The sequence diagram (docs/diagrams/post-sequence.png) shows that a POST request passes through every layer in order. ProductServiceTest replaces the repository with a Mockito mock, so the service is tested without real storage. The layer audit above found no violations.

### 4. The trade-off
Storage is in memory, which keeps the project simple and focused on object-oriented design. The cost is that all added products are lost when the application restarts, and two running copies would not share data. Moving to a database would need a new class that implements ProductRepository, plus database setup, but ProductService would not need to change.

## Still to do

1. Add one @WebMvcTest for ProductController (LO3, T10b) - by 3 January 2027
2. Write the sustainability and ethics points for the report (LO4) - by 6 January 2027# Architecture Notes

## Layer audit

A - Pass. ProductController does not use a repository. It only calls ProductService.
B - Pass. ProductService does not use ResponseEntity, HttpStatus or any other HTTP class.
C - Pass. Each ProductController method only calls one ProductService method and has no business rules.
D - Pass. ProductService throws ProductNotFoundException, and GlobalExceptionHandler turns it into a 404.
E - Pass. ProductService depends on the ProductRepository interface, not on InMemoryProductRepository.
F - Pass. Constructor injection is used everywhere, with no @Autowired fields and no "new ProductService" in src/main/java.
G - Pass. ProductController and ProductService have only one final field each, so no request data is stored in them.

## Architecture rationale

### 1. The architecture
The application uses three layers. ProductController handles HTTP requests only, ProductService holds the business logic, and InMemoryProductRepository stores the data behind the ProductRepository interface.

### 2. Why I chose it
ProductService depends on the ProductRepository interface and not on a concrete class, so coupling between the business logic and the storage is low. Cohesion is high because each class has one job. For example, only GlobalExceptionHandler turns a missing product into a 404.

### 3. The evidence
The class diagram (docs/diagrams/class-diagram.png) shows ProductService pointing to the interface. The sequence diagram (docs/diagrams/post-sequence.png) shows that a POST request passes through every layer in order. ProductServiceTest replaces the repository with a Mockito mock, so the service is tested without real storage. The layer audit above found no violations.

### 4. The trade-off
Storage is in memory, which keeps the project simple and focused on object-oriented design. The cost is that all added products are lost when the application restarts, and two running copies would not share data. Moving to a database would need a new class that implements ProductRepository, plus database setup, but ProductService would not need to change.

