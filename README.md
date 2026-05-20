# TreeCalc

A simple command-line application that parses and evaluates mathematical expressions using an expression tree.

## Getting Started

To get a copy of the project up and running on your local machine, follow these steps:

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/sagiv23/TreeCalc.git
    cd TreeCalc
    ```

2.  **Compile the Java source files:**
    Navigate to the `src` directory and compile the Java files.
    ```bash
    javac src/Main.java src/nodes/*.java src/nodes/operators/*.java src/parser/*.java
    ```
    Alternatively, if you are using an IDE like IntelliJ IDEA or Eclipse, you can import the project and build it directly.

3.  **Run the application:**
    From the project root directory, execute the `Main` class.
    ```bash
    java -cp src Main
    ```
    This will run the predefined test expressions and print their results.

## Usage

The application evaluates mathematical expressions. The `Main` class contains several example expressions that demonstrate its capabilities, including:
*   Basic arithmetic operations (`+`, `-`, `*`, `/`)
*   Parentheses for grouping expressions
*   Handling of unary minus

You can modify the `testExpressions` array in `src/Main.java` to test your own expressions.

## Contributing

Contributions are welcome! If you'd like to contribute, please fork the repository and create a pull request.

## License

This project is licensed under the MIT License - see the LICENSE.md file for details (if applicable, otherwise specify "No License" or add appropriate license info).