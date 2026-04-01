import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string of parentheses: ");
        String s = sc.nextLine();

        boolean result = isBalanced(s);
        if (result){
            System.out.println("Parentheses are BALANCED and properly paired.");
        } else {
            System.out.println("Parentheses are NOT balanced or paired.");
        }
    }

    public static boolean isBalanced(String s){
        Deque<Character> stack = new ArrayDeque<>();

        char[] chars = s.toCharArray();
        for (char c : chars) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!isMatching(top,c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static boolean isMatching(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '[' && close == ']') ||
                (open == '{' && close == '}');
    }
}