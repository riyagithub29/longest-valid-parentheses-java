package arrays;
import java.util.Stack;

public class LongestValidParenthesesSolver {

    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LongestValidParenthesesSolver solver = new LongestValidParenthesesSolver();

        System.out.println("Input: \"(()\"");
        System.out.println("Output: " + solver.longestValidParentheses("(()"));

        System.out.println("Input: \")()())\"");
        System.out.println("Output: " + solver.longestValidParentheses(")()())"));

        System.out.println("Input: \"\"");
        System.out.println("Output: " + solver.longestValidParentheses(""));

        System.out.println("Input: \"()(()\"");
        System.out.println("Output: " + solver.longestValidParentheses("()(()"));

        System.out.println("Input: \"((()))\"");
        System.out.println("Output: " + solver.longestValidParentheses("((()))"));
    }
}