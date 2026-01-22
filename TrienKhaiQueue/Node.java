package TrienKhaiQueue;

class Node {
    public int data;
    public Node link;

    public Node(int data) {
        this.data = data;
        this.link = null;
    }
}

class Queue {
    public Node front;
    public Node rear;
}

class Solution {

    public void enQueue(Queue q, int value) {
        Node temp = new Node(value);

        if (q.front == null) {
            q.front = temp;
        } else {
            q.rear.link = temp;
        }

        q.rear = temp;
        q.rear.link = q.front;
    }

    public Node deQueue(Queue q) {
        // B1: Kiểm tra hàng đợi trống hay không
        if (q.front == null) {
            return null;
        }

        Node temp = q.front;
        if (q.front == q.rear) {
            q.front = null;
            q.rear = null;
        } else {
            q.front = q.front.link;
            q.rear.link = q.front;
        }
        return temp;
    }

    public void displayQueue(Queue q) {
        Node temp = q.front;
        if (temp == null) {
            System.out.println("Hàng đợi trống!");
            return;
        }
        System.out.print("Các phần tử trong hàng đợi: ");
        while (temp.link != q.front) {
            System.out.printf("%d ", temp.data);
            temp = temp.link;
        }
        System.out.printf("%d\n", temp.data);
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        Solution sol = new Solution();

        sol.enQueue(q, 14);
        sol.enQueue(q, 22);
        sol.enQueue(q, -6);
        sol.displayQueue(q);

        System.out.println("Lấy ra: " + sol.deQueue(q).data);
        System.out.println("Lấy ra: " + sol.deQueue(q).data);
        sol.displayQueue(q);

        sol.enQueue(q, 9);
        sol.enQueue(q, 20);
        sol.displayQueue(q);
    }
}
