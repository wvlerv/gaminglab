package com.gaminglab.product;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ProductCategoryConverter implements AttributeConverter<ProductCategory, String> {

    @Override
    public String convertToDatabaseColumn(ProductCategory category) {
        return category == null ? null : category.getLabel();
    }

    @Override
    public ProductCategory convertToEntityAttribute(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return ProductCategory.fromLabel(value);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }
}
