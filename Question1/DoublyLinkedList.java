public class DoublyLinkedList {

    // ========== Node Class ==========
    class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    // ========== Insert at Beginning ==========
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // ========== Insert at End ==========
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // ========== Display Forward ==========
    public void displayForward() {
        Node temp = head;
        System.out.print("Forward: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // ========== Display Backward ==========
    public void displayBackward() {
        Node temp = tail;
        System.out.print("Backward: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // ========== Delete First Node ==========
    public void deleteFirst() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    // ========== Delete Last Node ==========
    public void deleteLast() {
        if (tail == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    // ========== Delete by Value ==========
    public void deleteByValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) return; // value not found

        if (temp == head) {
            deleteFirst();
        } else if (temp == tail) {
            deleteLast();
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }

    // ========== Delete Before Given Value ==========
    public void deleteBeforeValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.prev == null) return;

        Node nodeToDelete = temp.prev;

        if (nodeToDelete == head) {
            deleteFirst();
        } else {
            nodeToDelete.prev.next = temp;
            temp.prev = nodeToDelete.prev;
        }
    }

    // ========== Delete After Given Value ==========
    public void deleteAfterValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) return;

        Node nodeToDelete = temp.next;

        if (nodeToDelete == tail) {
            deleteLast();
        } else {
            temp.next = nodeToDelete.next;
            nodeToDelete.next.prev = temp;
        }
    }

    // ========== Find Min ==========
    public int findMin() {
        int min = Integer.MAX_VALUE;
        Node temp = head;

        while (temp != null) {
            if (temp.data < min)
                min = temp.data;
            temp = temp.next;
        }
        return min;
    }

    // ========== Find Max ==========
    public int findMax() {
        int max = Integer.MIN_VALUE;
        Node temp = head;

        while (temp != null) {
            if (temp.data > max)
                max = temp.data;
            temp = temp.next;
        }
        return max;
    }

   }