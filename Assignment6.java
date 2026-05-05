import java.util.*;

class Assignment6 {

    static class TAC {
        String lhs, op1, op, op2;

        TAC(String lhs, String op1, String op, String op2) {
            this.lhs = lhs;
            this.op1 = op1;
            this.op = op;
            this.op2 = op2;
        }

        public String toString() {
            if (op.equals("=")) return lhs + " = " + op1;
            return lhs + " = " + op1 + " " + op + " " + op2;
        }
    }

    // Check if string is number
    static boolean isNumber(String s) {
        return s.matches("-?\\d+");
    }

    // Constant Folding
    static void constantFolding(List<TAC> code) {
        for (TAC t : code) {
            if (isNumber(t.op1) && isNumber(t.op2)) {
                int a = Integer.parseInt(t.op1);
                int b = Integer.parseInt(t.op2);
                int result = 0;

                switch (t.op) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/": result = a / b; break;
                }

                t.op = "=";
                t.op1 = String.valueOf(result);
                t.op2 = "";
            }
        }
    }

    // Copy Propagation
    static void copyPropagation(List<TAC> code) {
        Map<String, String> map = new HashMap<>();

        for (TAC t : code) {
            if (t.op.equals("=")) {
                map.put(t.lhs, t.op1);
            } else {
                if (map.containsKey(t.op1)) t.op1 = map.get(t.op1);
                if (map.containsKey(t.op2)) t.op2 = map.get(t.op2);
            }
        }
    }

    // Dead Code Elimination
    static void deadCodeElimination(List<TAC> code) {
        Set<String> used = new HashSet<>();

        // Mark used variables
        for (TAC t : code) {
            if (!t.op.equals("=")) {
                used.add(t.op1);
                used.add(t.op2);
            }
        }

        // Remove unused assignments
        code.removeIf(t -> !used.contains(t.lhs));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<TAC> code = new ArrayList<>();

        System.out.print("Enter number of TAC statements: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter TAC (format: x = y op z OR x = y):");

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            if (parts.length == 3) {
                code.add(new TAC(parts[0], parts[2], "=", ""));
            } else {
                code.add(new TAC(parts[0], parts[2], parts[3], parts[4]));
            }
        }

        System.out.println("\nOriginal Code:");
        code.forEach(System.out::println);

        constantFolding(code);
        copyPropagation(code);
        deadCodeElimination(code);

        System.out.println("\nOptimized Code:");
        code.forEach(System.out::println);

        sc.close();
    }
}


//  D:\LPCC_Assignment> java Assignment6                                                                                      
// Enter number of TAC statements: 5
// t1 = 2 + 3
// t2 = t1
// t3 = t2 + 4
// t4 = t3
// Enter TAC (format: x = y op z OR x = y):
// t5 = t4 + 0

// Original Code:
// t1 = 2 + 3
// t2 = t1
// t3 = t2 + 4
// t4 = t3
// t5 = t4 + 0

// Optimized Code:
// t1 = 5
// t3 = t1 + 4
// PS D:\LPCC_Assignment> 