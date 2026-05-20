package nodes.operators;

import nodes.ExpressionNode;
import nodes.OperatorNode;

public class DivisionNode extends OperatorNode {
    public DivisionNode(ExpressionNode left, ExpressionNode right) {
        super(left, right);
    }

    @Override
    public double evaluate() {
        return left.evaluate() / right.evaluate();
    }
}
