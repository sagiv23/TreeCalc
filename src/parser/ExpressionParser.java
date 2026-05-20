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

/**
 * A parser for mathematical expressions that converts an infix expression string
 * into an expression tree (Abstract Syntax Tree) using the Shunting-yard algorithm
 * and then builds the tree from the postfix notation.
 */
public class ExpressionParser {

    /**
     * Parses a given mathematical expression string and constructs an expression tree.
     * The parsing process involves converting the infix expression to postfix (Reverse Polish Notation)
     * and then building an expression tree from the postfix notation.
     *
     * @param expression The mathematical expression string to parse.
     * @return The root node of the constructed expression tree.
     * @throws IllegalArgumentException if the expression is invalid or contains unsupported characters.
     * @throws ArithmeticException      if there's a division by zero during evaluation (though parsing itself doesn't evaluate).
     */
    public static ExpressionNode parse(String expression) {
        expression = expression.replaceAll("\\s+", ""); // Remove all whitespace

        Queue<String> outputQueue = new LinkedList<>(); // For postfix notation
        Stack<String> operatorStack = new Stack<>(); // For operators and parentheses

        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);
            String token = String.valueOf(c);

            // Handle numbers (including decimals and unary minus)
            if (Character.isDigit(c) || c == '.' || (c == '-' && isUnaryMinus(expression, i))) {
                StringBuilder sb = new StringBuilder();

                // Handle unary minus
                if (c == '-') {
                    sb.append('-');
                    i++;
                }

                // Append digits and decimal points
                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i));
                    i++;
                }

                outputQueue.add(sb.toString());
                continue; // Continue to the next iteration of the while loop
            } else if (isOperator(token)) {
                // Handle operators
                while (!operatorStack.isEmpty() && isOperator(operatorStack.peek()) &&
                        getPrecedence(operatorStack.peek()) >= getPrecedence(token)) {
                    outputQueue.add(operatorStack.pop());
                }
                operatorStack.push(token);
            } else if (token.equals("(")) {
                // Handle opening parenthesis
                operatorStack.push(token);
            } else if (token.equals(")")) {
                // Handle closing parenthesis
                while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                    outputQueue.add(operatorStack.pop());
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().equals("(")) {
                    operatorStack.pop(); // Pop the opening parenthesis
                } else {
                    throw new IllegalArgumentException("Mismatched parentheses in expression: " + expression);
                }
            } else {
                throw new IllegalArgumentException("Invalid character in expression: " + c);
            }
            i++;
        }

        // Pop any remaining operators from the stack to the output queue
        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().equals("(") || operatorStack.peek().equals(")")) {
                throw new IllegalArgumentException("Mismatched parentheses in expression: " + expression);
            }
            outputQueue.add(operatorStack.pop());
        }

        return buildTreeFromPostfix(outputQueue);
    }

    /**
     * Determines if a minus sign at a given index is a unary minus.
     * A minus is unary if it's at the beginning of the expression or
     * if it follows an operator or an opening parenthesis.
     *
     * @param expr  The full expression string.
     * @param index The index of the minus character.
     * @return true if it's a unary minus, false otherwise.
     */
    private static boolean isUnaryMinus(String expr, int index) {
        if (index == 0) return true; // Minus at the beginning of the expression
        char prev = expr.charAt(index - 1);
        return isOperator(String.valueOf(prev)) || prev == '('; // Minus after an operator or '('
    }

    /**
     * Checks if a given token is one of the supported arithmetic operators (+, -, *, /).
     *
     * @param token The string token to check.
     * @return true if the token is an operator, false otherwise.
     */
    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    /**
     * Returns the precedence level of an operator. Higher number means higher precedence.
     * Multiplication and division have higher precedence than addition and subtraction.
     *
     * @param operator The operator token.
     * @return An integer representing the precedence level.
     */
    private static int getPrecedence(String operator) {
        if (operator.equals("+") || operator.equals("-")) return 1;
        if (operator.equals("*") || operator.equals("/")) return 2;
        return 0; // For non-operators or parentheses
    }

    /**
     * Builds an expression tree from a queue of tokens in postfix (Reverse Polish Notation) order.
     *
     * @param postfixQueue A queue containing the tokens of the expression in postfix order.
     * @return The root {@link ExpressionNode} of the constructed tree.
     * @throws IllegalArgumentException if the postfix expression is invalid (e.g., too many operators or operands).
     */
    private static ExpressionNode buildTreeFromPostfix(Queue<String> postfixQueue) {
        Stack<ExpressionNode> nodeStack = new Stack<>();

        while (!postfixQueue.isEmpty()) {
            String token = postfixQueue.poll();

            if (!isOperator(token)) {
                // If it's a number, create a NumberNode and push it to the stack
                nodeStack.push(new NumberNode(Double.parseDouble(token)));
            } else {
                // If it's an operator, pop two operands, create an operator node, and push it back
                if (nodeStack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: not enough operands for operator " + token);
                }
                ExpressionNode rightChild = nodeStack.pop();
                ExpressionNode leftChild = nodeStack.pop();

                ExpressionNode operatorNode = switch (token) {
                    case "+" -> new AdditionNode(leftChild, rightChild);
                    case "-" -> new SubtractionNode(leftChild, rightChild);
                    case "*" -> new MultiplicationNode(leftChild, rightChild);
                    case "/" -> new DivisionNode(leftChild, rightChild);
                    default -> null; // Should not happen if isOperator is correct
                };
                nodeStack.push(operatorNode);
            }
        }

        if (nodeStack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression: too many operands or operators");
        }
        return nodeStack.pop();
    }
}