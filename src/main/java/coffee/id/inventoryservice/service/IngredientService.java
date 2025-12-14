package coffee.id.inventoryservice.service;

import coffee.id.inventoryservice.model.response.IngredientResponse;
import coffee.id.inventoryservice.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IngredientService {
    private final IngredientRepository ingredientRepository;

    public List<IngredientResponse> getAllIngredients() {
        return ingredientRepository.findByActiveTrue()
                .stream()
                .map(i -> new IngredientResponse(
                        i.getId(),
                        i.getCode(),
                        i.getName(),
                        i.getUnit().getName(),
                        i.getCurrentStock(),
                        i.getMinimumStock()
                ))
                .toList();
    }
}
