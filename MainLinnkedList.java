public class MainLinnkedList {
    public static void main(String[] args) {
        LinkedListt list = new LinkedListt();
        list.insertFirst(2);
        list.insertFirst(4);
        list.insertFirst(5);
        list.insertFirst(6);
        list.display();
        list.insertLast(11);
        list.display();
        list.insertAtParticular(12, 4);
        list.display();
        System.out.println(list.deleteFirst());
        list.display();
        System.out.println(list.deleteLast());
        

    }
}
