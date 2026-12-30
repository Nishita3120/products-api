package uk.ac.westminster.products_api.exception;

// Unchecked, because it extends RuntimeException
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
