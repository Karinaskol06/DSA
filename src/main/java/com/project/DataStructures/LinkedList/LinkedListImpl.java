package com.project.DataStructures.LinkedList;

public class LinkedListImpl {
//    Node head;
//
//    public static class Node {
//        int data;
//        Node next;
//
//        public Node(int data) {
//            this.data = data;
//            this.next = null;
//        }
//    }
//
//    public static void main(String[] args) {
//
//        LinkedListImpl linkedList = new LinkedListImpl();
//
//        //assign values
//        linkedList.head = new Node(100);
//        Node second = new Node(200);
//        Node third = new Node(300);
//        Node fourth = new Node(400);
//
//        //connect nodes
//        linkedList.head.next = second;
//        second.next = third;
//        third.next = fourth;
//
//        //print values
//        while (linkedList.head != null) {
//            System.out.println(linkedList.head.data);
//            linkedList.head = linkedList.head.next;
//        }
//    }


    Node head;

    public static class Node {
        String value;
        Node nextEl;

        public Node(String valConstructor) {
            this.value = valConstructor;
            nextEl = null;
        }
    }

    public static void main(String[] args) {

        //create an instance
        LinkedListImpl linkedList = new LinkedListImpl();

        //initialize nodes
        linkedList.head = new Node("Head node");

        Node secondNode = new Node("I am a second node");
        Node thirdNode = new Node("I am a third node");
        Node fourthNode = new Node("I am a fourth node");

        //connect them
        linkedList.head.nextEl = secondNode;
        linkedList.head.nextEl.nextEl = thirdNode;
        linkedList.head.nextEl.nextEl.nextEl = fourthNode;

        //print their values out
        while (linkedList.head != null) {
            System.out.println(linkedList.head.value);
            linkedList.head = linkedList.head.nextEl;
        }
    }
}
