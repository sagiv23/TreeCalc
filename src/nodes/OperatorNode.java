package nodes;

public abstract class OperatorNode extends ExpressionNode {
    protected ExpressionNode left;
    protected ExpressionNode right;

    public OperatorNode(ExpressionNode left, ExpressionNode right) {
        this.left = left;
        this.right = right;
    }
}
