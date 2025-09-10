package com.project.DataStructures.LinkedList;

public class LinkedListOperations {

    Node head;

    public static class Node {
        int value;
        Node next;

        public Node (int val) {
            this.value = val;
            this.next = null;
        }
    }

    //insert at the beginning
    public void insertBegin(int newVal) {
        Node newNode = new Node(newVal);
        newNode.next = head;
        head = newNode;
    }

    //insert inside the list
    public void insertBetween(int newVal, Node prevNode) {
        if (prevNode == null) {
            System.out.println("Previous node cannot be null");
            return;
        }
        Node newNode = new Node(newVal);
        newNode.next = prevNode.next;
        prevNode.next = newNode;

    }

    //insert at the end
    public void insertEnd(int newVal) {
        //allocate memory for a new node
        Node newNode = new Node(newVal);

        //if list is empty, new node = head
        if (head == null) {
            head = newNode;
        }

        //new node is the last, so it's next val = 0
        newNode.next = null;

        //traversing the list to get the last el
        Node current = head;
        while (current.next != null) {
            //moving to the next node
            current = current.next;
        }

        //next el of the last node will be new node
        current.next = newNode;

    }

    //delete node
    public void delete(int pos) {
        //if list is empty
        if (head == null) return;

        //if we delete the first node
        Node current = head;
        if (pos == 0) {
            head = current.next;
            return;
        }

        //finding a previous el
        for (int i = 0; i < pos - 1; i++) {
            current = current.next;
            if (current == null || current.next == null) return;
        }

        current.next = current.next.next;
    }

    //search a node
    public boolean search(int value) {
        Node current = head;
        while (current != null) {
            if (current.value == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //sort the linked list
    public void sortList() {

        Node current = head;
        Node nextNode = null;
        int temp;

        if (head == null) {
            return;
        } else {
            //traversing
            while (current.next != null) {
                //get next el
                nextNode = current.next;
                while (nextNode != null) {
                    if (current.value > nextNode.value) {
                        temp = current.value;
                        current.value = nextNode.value;
                        nextNode.value = temp;
                    }
                    nextNode = nextNode.next;
                }
                current = current.next;
            }

        }
    }

    //print linked list
    public void printList() {
        Node nodeToPrint = head;
        while (nodeToPrint != null) {
            System.out.print(nodeToPrint.value + " ");
            nodeToPrint = nodeToPrint.next;
        }
    }


    public static void main(String[] args) {
        LinkedListOperations list = new LinkedListOperations();
        list.insertBegin(111);
        list.insertEnd(999);
        list.insertBetween(202, list.head);
        list.insertBegin(404);

        //404 111 202 999
        list.printList();
        list.sortList();
        list.delete(3);
        System.out.println();
        System.out.println(list.search(404));
        list.printList();

    }
}
