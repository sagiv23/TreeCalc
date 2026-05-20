package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

public class SubtractionNode extends OperatorNode {
    public SubtractionNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    @Override
    public double evaluate() {
        return left.evaluate() - right.evaluate();
    }
}
