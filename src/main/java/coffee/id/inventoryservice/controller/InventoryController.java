package coffee.id.inventoryservice.controller;

import coffee.id.inventoryservice.model.response.IngredientResponse;
import coffee.id.inventoryservice.model.response.StockMovementResponse;
import coffee.id.inventoryservice.service.IngredientService;
import coffee.id.inventoryservice.service.StockMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final IngredientService ingredientService;
    private final StockMovementService stockMovementService;

    @GetMapping("/ingredients")
    public List<IngredientResponse> getIngredients() {
        return ingredientService.getAllIngredients();
    }

    @GetMapping("/ingredients/{id}/movements")
    public List<StockMovementResponse> getStockMovements(@PathVariable Long id) {
        return stockMovementService.getMovementById(id);
    }
}
