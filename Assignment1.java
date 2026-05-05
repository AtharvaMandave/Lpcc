import java.util.*;

class Assignment1 {

    static class Symbol {
        String name;
        int address;

        Symbol(String name, int address) {
            this.name = name;
            this.address = address;
        }
    }

    static class Literal {
        String value;
        int address;

        Literal(String value, int address) {
            this.value = value;
            this.address = address;
        }
    }

    static Map<String, Integer> opcode = new HashMap<>();
    static Map<String, Integer> registers = new HashMap<>();

    static {
        opcode.put("STOP", 0);
        opcode.put("ADD", 1);
        opcode.put("SUB", 2);
        opcode.put("MULT", 3);
        opcode.put("MOVER", 4);
        opcode.put("MOVEM", 5);
        opcode.put("COMP", 6);
        opcode.put("BC", 7);
        opcode.put("DIV", 8);
        opcode.put("READ", 9);
        opcode.put("PRINT", 10);

        registers.put("AREG", 1);
        registers.put("BREG", 2);
        registers.put("CREG", 3);
        registers.put("DREG", 4);
    }

    public static void main(String[] args) {

        String[] program = {
                "START 200",
                "MOVER AREG, ='5'",
                "ADD BREG, ='1'",
                "LOOP SUB AREG, BREG",
                "MOVEM AREG, RESULT",
                "BC LT, LOOP",
                "RESULT DS 1",
                "END"
        };

        List<Symbol> symtab = new ArrayList<>();
        List<Literal> littab = new ArrayList<>();
        List<Integer> pooltab = new ArrayList<>();
        List<String> ic = new ArrayList<>();

        int lc = 0;
        pooltab.add(0);

        // 🔷 PASS 1
        for (String line : program) {
            String[] parts = line.replace(",", "").split("\\s+");

            if (parts[0].equals("START")) {
                lc = Integer.parseInt(parts[1]);
                ic.add("(AD,01) (C," + lc + ")");
            }

            else if (opcode.containsKey(parts[0])) {
                String inst = parts[0];
                int op = opcode.get(inst);

                String reg = parts.length > 1 ? parts[1] : "";
                String operand = parts.length > 2 ? parts[2] : "";

                String regCode = registers.containsKey(reg) ? "(" + registers.get(reg) + ")" : "";

                if (operand.startsWith("='")) {
                    littab.add(new Literal(operand, -1));
                    ic.add("(IS," + String.format("%02d", op) + ") " + regCode + " (L," + littab.size() + ")");
                } else if (!operand.isEmpty()) {
                    int index = getSymbolIndex(symtab, operand);
                    ic.add("(IS," + String.format("%02d", op) + ") " + regCode + " (S," + index + ")");
                } else {
                    ic.add("(IS," + String.format("%02d", op) + ")");
                }

                lc++;
            }

            else if (parts[0].equals("END")) {
                ic.add("(AD,02)");

                // Assign addresses to literals
                for (int i = pooltab.get(pooltab.size() - 1); i < littab.size(); i++) {
                    littab.get(i).address = lc++;
                }

                pooltab.add(littab.size());
            }

            else if (parts[0].equals("DS")) {
                ic.add("(DL,01) (C," + parts[1] + ")");
                lc += Integer.parseInt(parts[1]);
            }

            else {
                // Label handling
                String label = parts[0];
                symtab.add(new Symbol(label, lc));

                if (parts.length > 1 && parts[1].equals("DS")) {
                    ic.add("(DL,01) (C," + parts[2] + ")");
                    lc += Integer.parseInt(parts[2]);
                }
            }
        }

        // 🔷 OUTPUT

        System.out.println("\n--- SYMBOL TABLE ---");
        for (int i = 0; i < symtab.size(); i++) {
            System.out.println((i + 1) + " " + symtab.get(i).name + " " + symtab.get(i).address);
        }

        System.out.println("\n--- LITERAL TABLE ---");
        for (int i = 0; i < littab.size(); i++) {
            System.out.println((i + 1) + " " + littab.get(i).value + " " + littab.get(i).address);
        }

        System.out.println("\n--- POOL TABLE ---");
        for (int i = 0; i < pooltab.size(); i++) {
            System.out.println((i + 1) + " " + pooltab.get(i));
        }

        System.out.println("\n--- INTERMEDIATE CODE ---");
        for (String s : ic) {
            System.out.println(s);
        }
    }

    static int getSymbolIndex(List<Symbol> symtab, String name) {
        for (int i = 0; i < symtab.size(); i++) {
            if (symtab.get(i).name.equals(name)) {
                return i + 1;
            }
        }
        symtab.add(new Symbol(name, -1));
        return symtab.size();
    }
}


// PS D:\LPCC_Assignment> javac Assignment1.java     
// PS D:\LPCC_Assignment> java Assignment1  


// What is a Two-Pass Macro Processor?

// A macro processor expands macros in assembly programs.

// 🔹 Pass 1 (Definition Phase)
// Identifies macro definitions (MACRO … MEND)
// Builds tables:
// MNT (Macro Name Table)
// MDT (Macro Definition Table)
// ALA (Argument List Array)
// 🔹 Pass 2 (Expansion Phase)
// Expands macro calls using tables
// Produces final expanded code