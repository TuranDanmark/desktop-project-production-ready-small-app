package test.java.logic;

import main.java.logic.Calculator;
import main.java.logic.Operation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void shouldAddNumbers() {
        // given
        calculator.input(new BigDecimal("5"));
        calculator.setOperation(Operation.ADD);

        // when
        calculator.input(new BigDecimal("3"));

        // then
        assertEquals(new BigDecimal("8"), calculator.getResult());
    }

    @Test
    void shouldDivideNumbersWithRounding() {
        calculator.input(new BigDecimal("10"));
        calculator.setOperation(Operation.DIVIDE);

        calculator.input(new BigDecimal("3"));

        assertEquals(new BigDecimal("3.33"), calculator.getResult());
    }

    @Test
    void shouldClearState() {
        calculator.input(new BigDecimal("10"));
        calculator.setOperation(Operation.ADD);
        calculator.input(new BigDecimal("5"));

        calculator.clear();

        assertEquals(BigDecimal.ZERO, calculator.getResult());
    }

    @Test
    void shouldFailOnDivisionByZero() {
        calculator.input(new BigDecimal("10"));
        calculator.setOperation(Operation.DIVIDE);

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.input(BigDecimal.ZERO)
        );
    }
}
