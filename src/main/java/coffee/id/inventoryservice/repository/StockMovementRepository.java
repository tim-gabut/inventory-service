package coffee.id.inventoryservice.repository;

import coffee.id.inventoryservice.model.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    List<StockMovement> findByIngredientIdOrderByCreatedAtDesc(Long ingredientId);
}
