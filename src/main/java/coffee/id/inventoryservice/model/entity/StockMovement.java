package coffee.id.inventoryservice.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "stock_movement")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockMovement {
    @Id
    private Long id;

    private Long transactionId;
    private Long ingredientId;

    private String movementType;
    private BigDecimal quantity;
    private ZonedDateTime createdAt;
}
