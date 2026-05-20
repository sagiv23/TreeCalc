package nodes;

/**
 * Represents a number in the expression tree.
 * This node holds a numeric value and returns it when evaluated.
 */
public class NumberNode extends ExpressionNode {
    private final double value;

    /**
     * Constructs a new NumberNode with the specified numeric value.
     *
     * @param value The numeric value this node represents.
     */
    public NumberNode(double value) {
        this.value = value;
    }

    /**
     * Evaluates the number node, returning its stored numeric value.
     *
     * @return The numeric value of this node.
     */
    @Override
    public double evaluate() {
        return value;
    }
}