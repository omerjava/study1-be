package book.study1.service;

import book.study1.entity.Product;
import book.study1.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getProducts() {
        return this.repository.findAll();
    }

    public Product getById(Long id) {
        return this.repository.findById(id).orElseThrow();
    }

    public Product saveProduct(Product product) {
        return this.repository.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        Product productFound = this.repository.findById(id).orElseThrow();
        if (!Objects.equals(productFound.getName(), product.getName())) {
            productFound.setName(product.getName());
        }
        if (!Objects.equals(productFound.getColor(), product.getColor())) {
            productFound.setColor(product.getColor());
        }
        if (!Objects.equals(productFound.getPrice(), product.getPrice())) {
            productFound.setPrice(product.getPrice());
        }
        if (!Objects.equals(productFound.getStock(), product.getStock())) {
            productFound.setStock(product.getStock());
        }

        return this.repository.save(productFound);
    }

    public void deleteProduct(Long id) {
        this.repository.deleteById(id);
    }
}
