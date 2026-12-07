package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class DiscountPolicyTest {

    @Test
    void noDiscountReturnsOriginalPrice() {
        DiscountPolicy policy = new NoDiscount();

        assertEquals(100.0, policy.apply(100.0));
    }

    @Test
    void noDiscountRejectsNegativePrice() {
        DiscountPolicy policy = new NoDiscount();

        assertThrows(
                IllegalArgumentException.class,
                () -> policy.apply(-1.0)
        );
    }

    @Test
    void percentDiscountReducesPrice() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertEquals(80.0, policy.apply(100.0));
    }

    @Test
    void percentDiscountRejectsInvalidPercent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PercentDiscount(120)
        );
    }

    @Test
    void calculatorCanUseDifferentDiscountPolicies() {
        PriceCalculator calculator =
                new PriceCalculator(new NoDiscount());

        assertEquals(100.0, calculator.calculate(100.0));

        calculator = new PriceCalculator(new PercentDiscount(20));

        assertEquals(80.0, calculator.calculate(100.0));
    }
}