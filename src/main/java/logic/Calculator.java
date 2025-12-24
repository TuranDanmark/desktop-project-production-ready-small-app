package main.java.logic;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculator {

    private BigDecimal result = BigDecimal.ZERO;
    private Operation pendingOperation;

    public void input(BigDecimal value) {
        if (pendingOperation == null) {
            result = value;
            return;
        }

        result = applyOperation(result, value, pendingOperation);
        pendingOperation = null;
    }

    public void setOperation(Operation operation) {
        this.pendingOperation = operation;
    }

    public BigDecimal getResult() {
        return result;
    }

    public void clear() {
        result = BigDecimal.ZERO;
        pendingOperation = null;
    }

    private BigDecimal applyOperation(
            BigDecimal left,
            BigDecimal right,
            Operation operation
    ) {
        return switch (operation) {
            case ADD -> left.add(right);
            case SUBTRACT -> left.subtract(right);
            case MULTIPLY -> left.multiply(right);
            case DIVIDE -> {
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                yield left.divide(right, 2, RoundingMode.HALF_UP);
            }
        };
    }

    public void calculate(BigDecimal bigDecimal) {
    }
}
