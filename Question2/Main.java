public class Main {
    public static void main(String[] args) {

        // -------- Part A: Array Queue --------
        System.out.println("=== Part A: Array Queue ===");
        ArrayQueue arrayQueue = new ArrayQueue(3);

        arrayQueue.enqueue(10);
        arrayQueue.enqueue(20);
        arrayQueue.enqueue(30);
        arrayQueue.enqueue(40);  // resize happens here

        arrayQueue.display();
        System.out.println("Peek: " + arrayQueue.peek());
        System.out.println("Min: " + arrayQueue.findMin());
        System.out.println("Max: " + arrayQueue.findMax());

        arrayQueue.dequeue();
        arrayQueue.display();

        // -------- Part B: Linked List Queue --------
        System.out.println("\n=== Part B: LinkedList Queue ===");
        LinkedListQueue linkedQueue = new LinkedListQueue();

        linkedQueue.enqueue(10);
        linkedQueue.enqueue(20);
        linkedQueue.enqueue(30);
        linkedQueue.enqueue(40);

        linkedQueue.display();
        System.out.println("Peek: " + linkedQueue.peek());
        System.out.println("Min: " + linkedQueue.findMin());
        System.out.println("Max: " + linkedQueue.findMax());

        linkedQueue.dequeue();
        linkedQueue.display();
    }
}
