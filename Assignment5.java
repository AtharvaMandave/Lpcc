import java.util.*;

class Assignment5 {

    static int tempCount = 1;

    // Function to check precedence
    static int precedence(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            default: return 0;
        }
    }

    // Convert infix to postfix
    static String infixToPostfix(String expr) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            // Operand
            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            }
            // Opening bracket
            else if (ch == '(') {
                stack.push(ch);
            }
            // Closing bracket
            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop();
            }
            // Operator
            else {
                while (!stack.isEmpty() &&
                       precedence(stack.peek()) >= precedence(ch)) {
                    postfix.append(stack.pop());
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    // Generate TAC from postfix
    static void generateTAC(String postfix) {
        Stack<String> stack = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);

            // Operand
            if (Character.isLetterOrDigit(ch)) {
                stack.push(String.valueOf(ch));
            }
            // Operator
            else {
                String op2 = stack.pop();
                String op1 = stack.pop();

                String temp = "t" + tempCount++;
                System.out.println(temp + " = " + op1 + " " + ch + " " + op2);

                stack.push(temp);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expr = sc.nextLine().replaceAll("\\s+", "");

        String postfix = infixToPostfix(expr);

        System.out.println("\nPostfix Expression: " + postfix);
        System.out.println("\nThree Address Code:");

        generateTAC(postfix);

        sc.close();
    }
}


// 🧾 What is Three Address Code (TAC)?
// Intermediate code used in compilers
// Each instruction has at most 3 addresses
// Uses temporary variables (t1, t2, ...)

// 👉 Example:

// a + b * c