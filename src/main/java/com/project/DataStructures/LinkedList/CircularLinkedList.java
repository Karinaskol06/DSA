package com.project.DataStructures.LinkedList;

public class CircularLinkedList {

    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }

        public Node() {}
    }

    public static Node addToEmpty (Node last, int data) {
        if (last != null) return last;

        Node nextNode = new Node(data);
        last = nextNode;
        //link to itself
        nextNode.next = last;

        return last;
    }

    public static Node insertAtFront (Node last, int data) {
        if (last == null) return addToEmpty(last, data);

        Node newNode = new Node(data);

        //make the new node point to the current one
        newNode.next = last.next;

        //update last next to point to a new node
        last.next = newNode;

        return last;
    }

    public static Node insertAtEnd (Node last, int data) {
        if (last == null) return addToEmpty(last, data);

        Node newNode = new Node(data);
        newNode.next = last.next;
        last.next = newNode;
        last = newNode;

        return last;
    }

    public static Node insertAfter (Node last, int data, int itemAfter) {
        if (last == null) return addToEmpty(last, data);

        Node searchedNode = last.next;
        do {
            if (searchedNode.data == itemAfter) {
                Node newNode = new Node(data);
                newNode.next = searchedNode.next;
                searchedNode.next = newNode;

                //new node becomes teh last node if we inserted after the last
                if (searchedNode == last) last = newNode;
            }
            searchedNode = searchedNode.next;
        } while (searchedNode != last.next);

        System.out.println("Given node is not present in the list");
        return last;
    }

    public static Node deleteNode (Node last, int valueToDel) {
        if (last == null) return null;

        if (last.data == valueToDel && last.next == null) {
            last = null; //delete it
            return last;
        }

        Node temp = last; //holds the last node
        Node del = new Node();

        if (last.data == valueToDel) {
            while (temp.next != last) {
                temp = temp.next;
            }
            //temp is el before the initial last
            temp.next = last.next;
        }

        while (temp.next != last && temp.next.data != valueToDel) {
            temp = temp.next;
        }

        if (temp.next.data == valueToDel) {
            del = temp.next;
            temp.next = del.next;
        }

        return last;
    }

    public static void traverse(Node last) {
        Node temp;
        if (last == null) {
            System.out.println("List is empty");
        }

        temp = last.next;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != last.next);
    }

    public static void main(String[] args) {
        Node last = null;

        //always reassigning the last
        last = addToEmpty(last, 6);

        last = insertAtEnd(last, 8);
        last = insertAtFront(last, 2);

        last = insertAfter(last, 10, 2);

        traverse(last);

        deleteNode(last, 8);
        traverse(last);
    }
}
