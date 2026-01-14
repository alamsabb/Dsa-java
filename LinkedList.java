class Node {
    int data;
    Node next;
}

// queue implentation
class LinkedList {
    static Node head;

    // first in
    public static void addNode(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        if (head == null) {
            head = newNode;
        } else {
            Node currNode = head;
            head = newNode;
            newNode.next = currNode;
        }

    }
    // first out

    public static void deleteNode() {
        if (head == null) {
            System.out.println("it is an empty list");
        } else {
            Node slast = head;
            Node lastNode = slast.next;
            while (lastNode.next != null) {
                slast = slast.next;
                lastNode = lastNode.next;
            }
            slast.next = null;
        }
    }

    // lifo
    public static void pushStackNode(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            head = newNode;
        } else {
            Node curNode = head;
            while (curNode.next != null) {
                curNode = curNode.next;
            }
            curNode.next = newNode;
        }
    }

    public static void printNode() {
        if (head == null) {
            System.out.println("it is an empty list");
        } else {
            Node currNode = head;
            while (currNode != null) {
                System.out.print(currNode.data + "->");
                currNode = currNode.next;
            }
        }
    }

    public static void main(String[] args) {
        // addNode(8);
        // addNode(9);
        // addNode(32);
        // printNode();
        // System.err.println();
        // deleteNode();
        // addNode(9);
        // addNode(54);
        // addNode(85);
        pushStackNode(20);
        pushStackNode(40);
        pushStackNode(50);
        pushStackNode(60);
        deleteNode();

        printNode();
    }
}