package KiemTraChuoi;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào chuỗi cần kiểm tra: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("Đây là chuỗi Palindrome.");
        } else {
            System.out.println("Đây không phải là chuỗi Palindrome.");
        }
    }

    public static boolean isPalindrome(String input) {
        String processedInput = input.toLowerCase().replaceAll("\\s+", "");

        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < processedInput.length(); i++) {
            char c = processedInput.charAt(i);
            queue.add(c);
            stack.push(c);
        }

        while (!queue.isEmpty()) {
            if (!queue.remove().equals(stack.pop())) {
                return false;
            }
        }

        return true;
    }
}
