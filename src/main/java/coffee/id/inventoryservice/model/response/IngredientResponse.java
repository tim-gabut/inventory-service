package coffee.id.inventoryservice.model.response;

import io.soabase.recordbuilder.core.RecordBuilder;

import java.math.BigDecimal;

@RecordBuilder
public record IngredientResponse (
        Long id,
        String code,
        String name,
        String unitName,
        BigDecimal currentStock,
        BigDecimal minimumStock
) {}
