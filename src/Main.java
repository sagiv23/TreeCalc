import nodes.ExpressionNode;
import parser.ExpressionParser;

/**
 * Main class for the TreeCalc application.
 * This class demonstrates the usage of the expression parser and evaluator.
 */
public class Main {
    /**
     * Main method to run the TreeCalc application.
     * It parses and evaluates a set of predefined expressions.
     *
     * @param args Command line arguments (not used in this application).
     */
    public static void main(String[] args) {
        String[] testExpressions = {
                "2 * 4 + 3",
                "2 * (4 + 3)",
                "5 + -3",
                "-3 * 5",
                "((2 + 3) * 4) / 2",
                "10 / (2 - 2)",
                "(((48 - 6 * 5) + (72 / 8)) / (3 + 2)) * (15 - (24 / 3)) + (((7 * 7) - 18) / (5 + 2)) - (36 / (2 * 3))"
        };

        for (int i = 0; i < testExpressions.length; i++) {
            String expr = testExpressions[i];
            try {
                ExpressionNode root = ExpressionParser.parse(expr);
                double result = root.evaluate();

                System.out.println(" Expression: " + expr);
                System.out.println(" Result: " + result);
                System.out.println("-----------------------------------");

            } catch (Exception e) {
                System.out.printf("Test %d failed for expression: %s\n", i + 1, expr);
                e.printStackTrace();
                System.out.println("-----------------------------------");
            }
        }
    }
}