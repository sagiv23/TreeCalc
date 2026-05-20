package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

/**
 * Represents an addition operation in the expression tree.
 * This node evaluates to the sum of its left and right child expressions.
 */
public class AdditionNode extends OperatorNode {
    /**
     * Constructs a new AdditionNode with the specified left and right child expressions.
     *
     * @param left  The left-hand side expression.
     * @param right The right-hand side expression.
     */
    public AdditionNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    /**
     * Evaluates the addition operation.
     *
     * @return The sum of the evaluation of the left and right child expressions.
     */
    @Override
    public double evaluate() {
        return left.evaluate() + right.evaluate();
    }
}