class DoubleLinkedList {
    DNode head, tail; // Memakai DNode

    public void insertFirst(String data) {
        DNode newNode = new DNode(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head; 
            head.prev = newNode; 
            head = newNode;      
        }
    }

    public void insertLast(String data) {
        DNode newNode = new DNode(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode; 
            newNode.prev = tail; 
            tail = newNode;      
        }
    }

    public void traverseForward() {
        DNode current = head;
        System.out.println("\nx: Forward Traversal:");
        while (current != null) {
            System.out.println("- " + current.data);
            current = current.next;
        }
    }

    public void traverseBackward() {
        DNode current = tail;
        System.out.println("\nx: Backward Traversal:");
        while (current != null) {
            System.out.println("- " + current.data);
            current = current.prev;
        }
    }
}