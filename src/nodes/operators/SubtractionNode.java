package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

/**
 * Represents a subtraction operation in the expression tree.
 * This node evaluates to the difference of its left and right child expressions.
 */
public class SubtractionNode extends OperatorNode {
    /**
     * Constructs a new SubtractionNode with the specified left and right child expressions.
     *
     * @param left  The left-hand side expression.
     * @param right The right-hand side expression.
     */
    public SubtractionNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    /**
     * Evaluates the subtraction operation.
     *
     * @return The difference of the evaluation of the left and right child expressions.
     */
    @Override
    public double evaluate() {
        return left.evaluate() - right.evaluate();
    }
}