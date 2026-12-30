# Testing Notes

1. I tested ProductService, DigitalProduct and InMemoryProductRepository in ProductServiceTest, DigitalProductTest and InMemoryProductRepositoryTest, because they hold the main rules for missing products, negative prices and the 0 to 20% discount limit, and my tests found a real bug where a 21% discount and a negative discount were both accepted.

2. The repository is mocked in ProductServiceTest, so when one of those tests fails I know the problem is in ProductService and not in how the products are stored.

3. My tests cover ProductService, DigitalProduct and InMemoryProductRepository, but the controller endpoints, the 404 response and the PhysicalProduct discount do not have their own tests yet.