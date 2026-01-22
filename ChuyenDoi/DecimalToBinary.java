package ChuyenDoi;

import java.util.Stack;

public class DecimalToBinary {
    public static void convert(int decimalNumber) {
        Stack<Integer> stack = new Stack<>();
        int originalNumber = decimalNumber;

        if (decimalNumber == 0) {
            System.out.println("Số nhị phân là: 0");
            return;
        }

        while (decimalNumber > 0) {
            int remainder = decimalNumber % 2;
            stack.push(remainder);
            decimalNumber = decimalNumber / 2;
        }

        System.out.print("Số thập phân " + originalNumber + " sang nhị phân là: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        convert(30);
    }
}
