package DaoNguocPhanTu;

import java.util.Arrays;
import java.util.Stack;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Mảng ban đầu: " + Arrays.toString(arr));

        Stack<Integer> stack = new Stack<>();

        for (int value : arr) {
            stack.push(value);
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = stack.pop();
        }

        System.out.println("Mảng sau khi đảo ngược: " + Arrays.toString(arr));
    }
}
