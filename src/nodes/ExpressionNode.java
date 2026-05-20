package nodes;

/**
 * Abstract base class for all nodes in the expression tree.
 * All concrete expression nodes must implement the {@link #evaluate()} method.
 */
public abstract class ExpressionNode {
    /**
     * Evaluates the expression represented by this node and its children.
     *
     * @return The double result of the evaluation.
     */
    public abstract double evaluate();
}