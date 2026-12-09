
package jp.educure.exercise07.problem5.inventoryservice.controller;

import jp.educure.exercise07.problem5.inventoryservice.service.InventoryService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/check-availability/{productId}")
    public String checkProductAvailability(
            @PathVariable Long productId) {

        return inventoryService.getAvailabilityMessage(productId);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        return "Invalid product ID: " + ex.getValue();
    }
}
