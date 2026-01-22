package DaoNguocPhanTu;

import java.util.Stack;

public class ReverseString {
    public static void main(String[] args) {
        String input = "Học lập trình cùng CodeGym";
        System.out.println("Chuỗi ban đầu: " + input);

        String[] words = input.split("\\s+");
        Stack<String> wStack = new Stack<>();

        for (String word : words) {
            wStack.push(word);
        }

        StringBuilder output = new StringBuilder();
        while (!wStack.isEmpty()) {
            output.append(wStack.pop());
            if (!wStack.isEmpty()) {
                output.append(" ");
            }
        }

        System.out.println("Chuỗi sau khi đảo: " + output.toString());
    }
}
