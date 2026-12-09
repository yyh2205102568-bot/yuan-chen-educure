
package jp.educure.exercise07.problem5.inventoryservice.service;

import org.springframework.stereotype.Service;
import jp.educure.exercise07.problem5.inventoryservice.repository.ProductRepository;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public boolean checkAvailability(Long productId) {
        if (productId == null) {
            return false;
        }

        return productId % 2 == 0;
    }

    public String getAvailabilityMessage(Long productId) {
        String productName = productRepository.findProductById(productId);

        if (checkAvailability(productId)) {
            return productName + " is available";
        } else {
            return productName + " is out of stock";
        }
    }
}
