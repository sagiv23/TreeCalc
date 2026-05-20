package parser;

import nodes.ExpressionNode;
import nodes.NumberNode;
import nodes.operators.AdditionNode;
import nodes.operators.DivisionNode;
import nodes.operators.MultiplicationNode;
import nodes.operators.SubtractionNode;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ExpressionParser {

    public static ExpressionNode parse(String expression) {
        expression = expression.replaceAll("\\s+", "");

        Queue<String> outputQueue = new LinkedList<>();
        Stack<String> operatorStack = new Stack<>();

        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);
            String token = String.valueOf(c);

            if (Character.isDigit(c) || c == '.' || (c == '-' && isUnaryMinus(expression, i))) {
                StringBuilder sb = new StringBuilder();

                if (c == '-') {
                    sb.append('-');
                    i++;
                }

                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i));
                    i++;
                }

                outputQueue.add(sb.toString());
                continue;
            } else if (isOperator(token)) {
                while (!operatorStack.isEmpty() && isOperator(operatorStack.peek()) &&
                        getPrecedence(operatorStack.peek()) >= getPrecedence(token)) {
                    outputQueue.add(operatorStack.pop());
                }
                operatorStack.push(token);
            } else if (token.equals("(")) {
                operatorStack.push(token);
            } else if (token.equals(")")) {
                while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                    outputQueue.add(operatorStack.pop());
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().equals("(")) {
                    operatorStack.pop();
                }
            }
            i++;
        }

        while (!operatorStack.isEmpty()) {
            outputQueue.add(operatorStack.pop());
        }

        return buildTreeFromPostfix(outputQueue);
    }

    private static boolean isUnaryMinus(String expr, int index) {
        if (index == 0) return true;
        char prev = expr.charAt(index - 1);
        return isOperator(String.valueOf(prev)) || prev == '(';
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static int getPrecedence(String operator) {
        if (operator.equals("+") || operator.equals("-")) return 1;
        if (operator.equals("*") || operator.equals("/")) return 2;
        return 0;
    }

    private static ExpressionNode buildTreeFromPostfix(Queue<String> postfixQueue) {
        Stack<ExpressionNode> nodeStack = new Stack<>();

        while (!postfixQueue.isEmpty()) {
            String token = postfixQueue.poll();

            if (!isOperator(token)) {
                nodeStack.push(new NumberNode(Double.parseDouble(token)));
            } else {
                ExpressionNode rightChild = nodeStack.pop();
                ExpressionNode leftChild = nodeStack.pop();

                ExpressionNode operatorNode = switch (token) {
                    case "+" -> new AdditionNode(leftChild, rightChild);
                    case "-" -> new SubtractionNode(leftChild, rightChild);
                    case "*" -> new MultiplicationNode(leftChild, rightChild);
                    case "/" -> new DivisionNode(leftChild, rightChild);
                    default -> null;
                };
                nodeStack.push(operatorNode);
            }
        }
        return nodeStack.pop();
    }
}
