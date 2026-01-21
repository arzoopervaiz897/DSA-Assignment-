public class LinkedListQueue {

    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front, rear;

    public LinkedListQueue() {
        front = rear = null;
    }

    // Enqueue
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Dequeue
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        int val = front.data;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    // Peek
    public int peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }

    // Find Min
    public int findMin() {
        if (front == null) return -1;
        int min = Integer.MAX_VALUE;
        Node temp = front;
        while (temp != null) {
            min = Math.min(min, temp.data);
            temp = temp.next;
        }
        return min;
    }

    // Find Max
    public int findMax() {
        if (front == null) return -1;
        int max = Integer.MIN_VALUE;
        Node temp = front;
        while (temp != null) {
            max = Math.max(max, temp.data);
            temp = temp.next;
        }
        return max;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        System.out.print("LinkedList Queue: ");
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
