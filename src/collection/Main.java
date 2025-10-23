package src.collection;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList doublyLinkedList = new DefaultDoublyLinkedList<>();
        doublyLinkedList.add("Ahihi");
        doublyLinkedList.add("Ahihuhu");

        System.out.println(doublyLinkedList.toString());

        doublyLinkedList.addFirst("first");
        doublyLinkedList.addLast("last");

        System.out.println(doublyLinkedList.toString());

//        System.out.println(doublyLinkedList.contains("Ahihi"));
//        System.out.println(doublyLinkedList.indexOf("Ahuhu"));
//
//        doublyLinkedList.removeAt(2);
//        System.out.println(doublyLinkedList.toString());
    }
}
