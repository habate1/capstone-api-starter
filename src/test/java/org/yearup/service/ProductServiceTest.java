package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;

import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertTrue;

@DataJpaTest
@Import(ProductService.class)
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    public void search_should_include_products_that_arent_featured() {
        // arrange
        int notFeaturedId = 1;

        // act
        List<Product> results = productService.search(null, null, null, null);

        // assert
        assertTrue(
                results.stream().anyMatch(p -> p.getProductId() == notFeaturedId),
                "Because a search with no filters should include non-featured products.");

    }

}
