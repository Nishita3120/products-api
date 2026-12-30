package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    // One constructor, so Spring passes in the ProductService automatically
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product in the catalogue. Responds 200 OK.")
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product with 200 OK. "
                    + "Responds 404 Not Found if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Product is abstract, so Jackson needs a concrete class to build from JSON (temporary fix)
    @Operation(summary = "Add a new digital product",
            description = "Saves the product and returns it with 201 Created. "
                    + "Responds 400 Bad Request if the price is negative.")
    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Removes the product and responds 204 No Content. "
                    + "Responds 404 Not Found if no product has this id.")
    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name",
            description = "Returns products whose name contains the given text. "
                    + "Upper and lower case matter. Returns an empty list if nothing matches.")
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(summary = "Get a summary of every product",
            description = "Returns one line of text for each product in the catalogue.")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}