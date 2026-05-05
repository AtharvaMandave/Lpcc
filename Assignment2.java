import java.util.*;

public class Assignment2 {

    // Macro Name Table Entry
    static class MNTEntry {
        String name;
        int mdtIndex;
        String[] parameters;

        MNTEntry(String name, int mdtIndex, String[] parameters) {
            this.name = name;
            this.mdtIndex = mdtIndex;
            this.parameters = parameters;
        }
    }

    static List<MNTEntry> MNT = new ArrayList<>();
    static List<String> MDT = new ArrayList<>();

    public static void main(String[] args) {

        String[] program = {
                "MACRO",
                "INCR &ARG1,&ARG2",
                "LDA &ARG1",
                "ADD &ARG2",
                "STA &ARG1",
                "MEND",
                "START",
                "INCR A,B",
                "END"
        };

        pass1(program);
        pass2(program);
    }

    // 🔷 PASS 1: Build MNT & MDT
    static void pass1(String[] program) {

        boolean inMacro = false;
        String macroName = "";
        int mdtIndex = 0;

        for (int i = 0; i < program.length; i++) {
            String line = program[i];

            if (line.equals("MACRO")) {
                inMacro = true;
                continue;
            }

            if (inMacro) {

                String[] parts = line.split("\\s+");

                // First line → macro header
                if (macroName.equals("")) {
                    macroName = parts[0];

                    String[] params = {};
                    if (parts.length > 1) {
                        params = parts[1].split(",");
                    }

                    MNT.add(new MNTEntry(macroName, mdtIndex, params));
                }

                MDT.add(line);
                mdtIndex++;

                if (line.equals("MEND")) {
                    inMacro = false;
                    macroName = "";
                }
            }
        }

        // 🔹 Print MNT
        System.out.println("---- PASS 1 ----");
        System.out.println("\nMNT:");
        for (int i = 0; i < MNT.size(); i++) {
            System.out.println((i + 1) + " " + MNT.get(i).name + " " + MNT.get(i).mdtIndex);
        }

        // 🔹 Print MDT
        System.out.println("\nMDT:");
        for (int i = 0; i < MDT.size(); i++) {
            System.out.println(i + " " + MDT.get(i));
        }
    }

    // 🔷 PASS 2: Expand Macros
    static void pass2(String[] program) {

        System.out.println("\n---- PASS 2 (EXPANDED CODE) ----");

        boolean skipMacro = false;

        for (int i = 0; i < program.length; i++) {
            String line = program[i];

            // Skip macro definitions
            if (line.equals("MACRO")) {
                skipMacro = true;
                continue;
            }

            if (skipMacro) {
                if (line.equals("MEND")) {
                    skipMacro = false;
                }
                continue;
            }

            String[] parts = line.split("\\s+");

            if (parts.length > 0 && isMacroCall(parts[0])) {
                expandMacro(parts[0], parts.length > 1 ? parts[1] : "");
            } else {
                System.out.println(line);
            }
        }
    }

    // Check if macro call
    static boolean isMacroCall(String name) {
        for (MNTEntry entry : MNT) {
            if (entry.name.equals(name)) return true;
        }
        return false;
    }

    // Expand macro safely
    static void expandMacro(String macroName, String argString) {

        MNTEntry entry = null;

        for (MNTEntry e : MNT) {
            if (e.name.equals(macroName)) {
                entry = e;
                break;
            }
        }

        if (entry == null) return;

        String[] actualArgs = argString.isEmpty() ? new String[0] : argString.split(",");

        Map<String, String> ALA = new HashMap<>();

        // Map formal → actual
        for (int i = 0; i < entry.parameters.length; i++) {
            if (i < actualArgs.length) {
                ALA.put(entry.parameters[i], actualArgs[i]);
            }
        }

        int mdtPointer = entry.mdtIndex + 1;

        while (mdtPointer < MDT.size() && !MDT.get(mdtPointer).equals("MEND")) {
            String line = MDT.get(mdtPointer);

            for (String key : ALA.keySet()) {
                line = line.replace(key, ALA.get(key));
            }

            System.out.println(line);
            mdtPointer++;
        }
    }
}


// 🧠 What is a Two-Pass Macro Processor?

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