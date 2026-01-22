package KtraDau;

import java.util.Stack;

public class BracketChecker {
    public static boolean checkBrackets(String expression) {
        Stack<Character> bStack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char sym = expression.charAt(i);

            if (sym == '(' || sym == '[' || sym == '{') {
                bStack.push(sym);
            }
            else if (sym == ')' || sym == ']' || sym == '}') {
                if (bStack.isEmpty()) {
                    return false;
                }

                char left = bStack.pop();

                if (!isMatchingPair(left, sym)) {
                    return false;
                }
            }
        }

        return bStack.isEmpty();
    }

    private static boolean isMatchingPair(char left, char right) {
        if (left == '(' && right == ')') return true;
        if (left == '[' && right == ']') return true;
        if (left == '{' && right == '}') return true;
        return false;
    }

    public static void main(String[] args) {
        String[] testCases = {
                "s * (s - a) * (s - b) * (s - c)",
                "(- b + (b2 - 4*a*c)^0.5) / 2*a",
                "s * (s - a) * (s - b * (s - c)",
                "s * (s - a) * s - b) * (s - c)",
                "(- b + (b^2 - 4*a*c)^(0.5/ 2*a))"
        };

        for (String str : testCases) {
            System.out.println(str + " -> " + (checkBrackets(str) ? "Well" : "Incorrect"));
        }
    }
}
