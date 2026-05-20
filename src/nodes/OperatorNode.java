package nodes;

/**
 * Abstract base class for all operator nodes in the expression tree.
 * Operator nodes typically have left and right child nodes which are expressions themselves.
 */
public abstract class OperatorNode extends ExpressionNode {
    protected ExpressionNode left;
    protected ExpressionNode right;

    /**
     * Constructs a new OperatorNode with the given left and right child expressions.
     *
     * @param left  The left-hand side expression.
     * @param right The right-hand side expression.
     */
    public OperatorNode(ExpressionNode left, ExpressionNode right) {
        this.left = left;
        this.right = right;
    }
}