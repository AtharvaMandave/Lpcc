import java.util.*;

public class Assignment3 {

    // Dictionaries for parts of speech
    static Set<String> nouns = new HashSet<>(Arrays.asList(
            "dog", "cat", "car", "city", "student", "teacher"
    ));

    static Set<String> verbs = new HashSet<>(Arrays.asList(
            "run", "eat", "drive", "study", "teach", "is", "are"
    ));

    static Set<String> adjectives = new HashSet<>(Arrays.asList(
            "big", "small", "fast", "slow", "happy", "sad"
    ));

    static Set<String> adverbs = new HashSet<>(Arrays.asList(
            "quickly", "slowly", "happily", "sadly"
    ));

    static Set<String> pronouns = new HashSet<>(Arrays.asList(
            "i", "you", "he", "she", "it", "we", "they"
    ));

    static Set<String> prepositions = new HashSet<>(Arrays.asList(
            "in", "on", "at", "by", "with", "under"
    ));

    static Set<String> conjunctions = new HashSet<>(Arrays.asList(
            "and", "or", "but", "because"
    ));

    static Set<String> determiners = new HashSet<>(Arrays.asList(
            "a", "an", "the", "this", "that"
    ));

    // Function to classify token
    public static String classify(String word) {
        word = word.toLowerCase();

        if (nouns.contains(word)) return "NOUN";
        else if (verbs.contains(word)) return "VERB";
        else if (adjectives.contains(word)) return "ADJECTIVE";
        else if (adverbs.contains(word)) return "ADVERB";
        else if (pronouns.contains(word)) return "PRONOUN";
        else if (prepositions.contains(word)) return "PREPOSITION";
        else if (conjunctions.contains(word)) return "CONJUNCTION";
        else if (determiners.contains(word)) return "DETERMINER";
        else return "UNKNOWN";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String input = sc.nextLine();

        // Tokenization (split by spaces)
        String[] tokens = input.split("\\s+");

        System.out.println("\nLexical Analysis Output:");
        for (String token : tokens) {
            String type = classify(token);
            System.out.println(token + " -> " + type);
        }

        sc.close();
    }
}



// What is a Lexical Analyzer?

// A lexical analyzer (scanner) is the first phase of a compiler. It:

// Takes input as a stream of characters
// Breaks it into tokens
// Classifies tokens based on rules

// 👉 In this program, instead of programming tokens like keywords or identifiers, we classify words into parts of speech (like noun, verb, etc.).

// 🎯 Objective of the Program

// The goal is to:

// Read a sentence
// Split it into words (tokens)
// Identify each word’s part of speech
// ⚙️ How the Program Works
// 1. Dictionaries (Token Definitions)

// We define sets of words for each POS category:

// static Set<String> nouns = new HashSet<>(Arrays.asList("dog", "cat", ...));

// 👉 These sets act like LEX rules, where:

// Each set = a token class
// Words inside = valid patterns
// 2. Tokenization (Breaking Input)
// String[] tokens = input.split("\\s+");
// The input sentence is split using spaces
// Each word becomes a token

// 📌 Example:

// "The student runs"
// → ["The", "student", "runs"]
// 3. Classification Function
// public static String classify(String word)

// This function:

// Converts word to lowercase
// Checks which set contains the word
// Returns its category

// 👉 Logic flow:


// Enter a sentence:
// The student runs quickly in the city
// javac -encoding UTF-8 Assignment3.java