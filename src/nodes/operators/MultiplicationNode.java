package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

/**
 * Represents a multiplication operation in the expression tree.
 * This node evaluates to the product of its left and right child expressions.
 */
public class MultiplicationNode extends OperatorNode {
    /**
     * Constructs a new MultiplicationNode with the specified left and right child expressions.
     *
     * @param left  The left-hand side expression.
     * @param right The right-hand side expression.
     */
    public MultiplicationNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    /**
     * Evaluates the multiplication operation.
     *
     * @return The product of the evaluation of the left and right child expressions.
     */
    @Override
    public double evaluate() {
        return left.evaluate() * right.evaluate();
    }
}