package com.jcwhmn.demo;

import com.jcwhmn.demo.entity.e2e.*;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ConverterE2ETest {

    @Test
    void orderDTO_shouldHaveOrderNumberFieldMatching() {
        assertThat(getFieldOrNull(OrderDTO.class, "orderNumber")).isNotNull();
        assertThat(getFieldOrNull(Order.class, "orderNumber")).isNotNull();
    }

    @Test
    void orderDTO_shouldHaveStringFieldsForDateTimeConversion() {
        assertThat(getFieldOrNull(OrderDTO.class, "createTimeStr")).isNotNull();
        assertThat(getFieldOrNull(OrderDTO.class, "shipDateStr")).isNotNull();
        assertThat(getFieldOrNull(OrderDTO.class, "paymentTimeStr")).isNotNull();
        assertThat(getFieldOrNull(OrderDTO.class, "deliveryTimeStr")).isNotNull();
    }

    @Test
    void order_shouldHaveProperDateTimeFields() {
        assertThat(getFieldOrNull(Order.class, "createTime")).isNotNull();
        assertThat(getFieldOrNull(Order.class, "shipDate")).isNotNull();
        assertThat(getFieldOrNull(Order.class, "paymentTime")).isNotNull();
        assertThat(getFieldOrNull(Order.class, "deliveryTime")).isNotNull();
    }

    @Test
    void productDTO_shouldHaveStringFieldsForNumericConversion() {
        assertThat(getFieldOrNull(ProductDTO.class, "priceStr")).isNotNull();
        assertThat(getFieldOrNull(ProductDTO.class, "stockStr")).isNotNull();
        assertThat(getFieldOrNull(ProductDTO.class, "weightStr")).isNotNull();
        assertThat(getFieldOrNull(ProductDTO.class, "viewsStr")).isNotNull();
    }

    @Test
    void product_shouldHaveProperNumericFields() {
        assertThat(getFieldOrNull(Product.class, "price")).isNotNull();
        assertThat(getFieldOrNull(Product.class, "stockQuantity")).isNotNull();
        assertThat(getFieldOrNull(Product.class, "weight")).isNotNull();
        assertThat(getFieldOrNull(Product.class, "views")).isNotNull();
    }

    @Test
    void articleDTO_shouldHaveStringFieldsForCollectionConversion() {
        assertThat(getFieldOrNull(ArticleDTO.class, "tagsStr")).isNotNull();
        assertThat(getFieldOrNull(ArticleDTO.class, "categoriesStr")).isNotNull();
        assertThat(getFieldOrNull(ArticleDTO.class, "authorsStr")).isNotNull();
        assertThat(getFieldOrNull(ArticleDTO.class, "viewCountsStr")).isNotNull();
    }

    @Test
    void article_shouldHaveProperCollectionFields() {
        assertThat(getFieldOrNull(Article.class, "tags")).isNotNull();
        assertThat(getFieldOrNull(Article.class, "categories")).isNotNull();
        assertThat(getFieldOrNull(Article.class, "authors")).isNotNull();
        assertThat(getFieldOrNull(Article.class, "viewCounts")).isNotNull();
    }

    @Test
    void customerDTO_shouldHaveMixedConversionFields() {
        assertThat(getFieldOrNull(CustomerDTO.class, "phoneNumbers")).isNotNull();
        assertThat(getFieldOrNull(CustomerDTO.class, "roles")).isNotNull();
        assertThat(getFieldOrNull(CustomerDTO.class, "preferences")).isNotNull();
        assertThat(getFieldOrNull(CustomerDTO.class, "registeredDateStr")).isNotNull();
        assertThat(getFieldOrNull(CustomerDTO.class, "lastLoginStr")).isNotNull();
        assertThat(getFieldOrNull(CustomerDTO.class, "accountBalanceStr")).isNotNull();
    }

    @Test
    void customer_shouldHaveProperFieldsForMixedConversion() {
        assertThat(getFieldOrNull(Customer.class, "phoneNumbers")).isNotNull();
        assertThat(getFieldOrNull(Customer.class, "roles")).isNotNull();
        assertThat(getFieldOrNull(Customer.class, "preferences")).isNotNull();
        assertThat(getFieldOrNull(Customer.class, "registeredDate")).isNotNull();
        assertThat(getFieldOrNull(Customer.class, "lastLogin")).isNotNull();
        assertThat(getFieldOrNull(Customer.class, "accountBalance")).isNotNull();
    }

    @Test
    void allEntitiesShouldHaveDefaultConstructor() {
        assertThat(hasDefaultConstructor(Order.class)).isTrue();
        assertThat(hasDefaultConstructor(OrderDTO.class)).isTrue();
        assertThat(hasDefaultConstructor(Product.class)).isTrue();
        assertThat(hasDefaultConstructor(ProductDTO.class)).isTrue();
        assertThat(hasDefaultConstructor(Article.class)).isTrue();
        assertThat(hasDefaultConstructor(ArticleDTO.class)).isTrue();
        assertThat(hasDefaultConstructor(Customer.class)).isTrue();
        assertThat(hasDefaultConstructor(CustomerDTO.class)).isTrue();
        assertThat(hasDefaultConstructor(Driver.class)).isTrue();
        assertThat(hasDefaultConstructor(Car.class)).isTrue();
        assertThat(hasDefaultConstructor(CarDTO.class)).isTrue();
    }

    @Test
    void carDTO_shouldHaveNestedFieldMappings() {
        assertThat(getFieldOrNull(CarDTO.class, "driverName")).isNotNull();
        assertThat(getFieldOrNull(CarDTO.class, "driverLicense")).isNotNull();
        assertThat(getFieldOrNull(CarDTO.class, "driverPhone")).isNotNull();
    }

    @Test
    void car_shouldHaveDriverField() {
        assertThat(getFieldOrNull(Car.class, "driver")).isNotNull();
        assertThat(getFieldOrNull(Driver.class, "name")).isNotNull();
        assertThat(getFieldOrNull(Driver.class, "licenseNumber")).isNotNull();
        assertThat(getFieldOrNull(Driver.class, "phone")).isNotNull();
    }

    @Test
    void carDTOShouldHaveNestedFieldSetters() {
        assertThat(getMethodOrNull(CarDTO.class, "setDriverName", String.class)).isNotNull();
        assertThat(getMethodOrNull(CarDTO.class, "setDriverLicense", String.class)).isNotNull();
        assertThat(getMethodOrNull(CarDTO.class, "setDriverPhone", String.class)).isNotNull();
    }

    private Field getFieldOrNull(Class<?> clazz, String fieldName) {
        try {
            return clazz.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            return null;
        }
    }

    private Method getMethodOrNull(Class<?> clazz, String methodName, Class<?>... paramTypes) {
        try {
            return clazz.getMethod(methodName, paramTypes);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private boolean hasDefaultConstructor(Class<?> clazz) {
        try {
            clazz.getDeclaredConstructor();
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }

    private Class<?> findGeneratedConverter(String dtoName) {
        String converterName = dtoName + "Converter";
        try {
            return Class.forName("com.jcwhmn.demo.entity.e2e." + converterName);
        } catch (ClassNotFoundException e) {
            return null;
        }
    }
}