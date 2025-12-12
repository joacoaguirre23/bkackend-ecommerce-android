package com.ecommerce.api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.repository.ProductRepository;

@Component
public class DataLoaderProducts implements CommandLineRunner {

    private final ProductRepository repo;

    public DataLoaderProducts(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repo.count() == 0) {
            repo.save(new Product("CHAQUETA EDITADA DESDE BACKEND", 34990.0, "chaqueta_hombre"));
            repo.save(new Product("Camisa Casual Hombre", 19990.0, "camisa_hombre"));
            repo.save(new Product("Pantalón Slim Fit Hombre", 27990.0, "pantalon_hombre"));
            repo.save(new Product("Vestido Floral Mujer", 29990.0, "vestido_mujer"));
            repo.save(new Product("Blusa Seda Mujer", 24990.0, "blusa_mujer"));
            repo.save(new Product("Jeans Skinny Mujer", 31990.0, "jeans_mujer"));
            repo.save(new Product("Polera Algodón Niño", 9990.0, "polera_nino"));
            repo.save(new Product("Vestido Niña", 15990.0, "vestido_nina"));
            repo.save(new Product("Parka Invierno Niño", 24990.0, "parka_nino"));
        }
    }
}
