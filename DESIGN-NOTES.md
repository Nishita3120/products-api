# Design Notes

1. Modularity: I applied dependency inversion in ProductService.java, which depends on the ProductRepository interface and not on InMemoryProductRepository, so business rules and storage are kept in separate classes.

2. Testability: ProductService now receives its repository through its constructor, so in ProductServiceTest I can give it a fake repository and test it without starting Spring or using the real storage.

3. Swap test: If I moved to a database, I would add one new class that implements ProductRepository and remove InMemoryProductRepository, but ProductService and ProductController would not change.