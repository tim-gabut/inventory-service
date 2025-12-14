package coffee.id.inventoryservice.model.response;

import io.soabase.recordbuilder.core.RecordBuilder;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@RecordBuilder
public record StockMovementResponse(
        Long id,
        Long transactionId,
        String movementType,
        BigDecimal quantity,
        ZonedDateTime createdAt
) {}
