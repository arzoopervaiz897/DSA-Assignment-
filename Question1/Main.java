public class Main {

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        // Insert at beginning
        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);

        // Insert at end
        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(5);
        dll.insertAtEnd(50);

        System.out.println("Initial Doubly Linked List:");
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\nAfter deleting first node:");
        dll.deleteFirst();
        dll.displayForward();

        System.out.println("\nAfter deleting last node:");
        dll.deleteLast();
        dll.displayForward();

        System.out.println("\nAfter deleting node with value 20:");
        dll.deleteByValue(20);
        dll.displayForward();

        System.out.println("\nAfter deleting node before value 30:");
        dll.deleteBeforeValue(30);
        dll.displayForward();

        System.out.println("\nAfter deleting node after value 20:");
        dll.deleteAfterValue(20);
        dll.displayForward();

        System.out.println("\nMinimum value in DLL: " + dll.findMin());
        System.out.println("Maximum value in DLL: " + dll.findMax());
    }
}

