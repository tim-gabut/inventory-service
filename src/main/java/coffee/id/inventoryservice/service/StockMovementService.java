package coffee.id.inventoryservice.service;

import coffee.id.inventoryservice.model.response.StockMovementResponse;
import coffee.id.inventoryservice.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockMovementService {
    private final StockMovementRepository stockMovementRepository;

    public List<StockMovementResponse> getMovementById(Long id) {
        return stockMovementRepository
                .findByIngredientIdOrderByCreatedAtDesc(id)
                .stream()
                .map(m -> new StockMovementResponse(
                        m.getId(),
                        m.getTransactionId(),
                        m.getMovementType(),
                        m.getQuantity(),
                        m.getCreatedAt()
                ))
                .toList();
    }
}
