package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

/**
 * Represents a division operation in the expression tree.
 * This node evaluates to the quotient of its left and right child expressions.
 */
public class DivisionNode extends OperatorNode {
    /**
     * Constructs a new DivisionNode with the specified left and right child expressions.
     *
     * @param left  The left-hand side expression.
     * @param right The right-hand side expression.
     */
    public DivisionNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    /**
     * Evaluates the division operation.
     *
     * @return The quotient of the evaluation of the left and right child expressions.
     * @throws ArithmeticException if the right-hand side evaluates to zero.
     */
    @Override
    public double evaluate() {
        double rightValue = right.evaluate();
        if (rightValue == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return left.evaluate() / rightValue;
    }
}