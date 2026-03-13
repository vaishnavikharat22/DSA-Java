public class DLLMain{
    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(11);
        list.insertFirst(12);
        list.insertFirst(13);
        list.insertFirst(14);
        list.insertFirst(15);
        list.insertAfter(13, 18);
        list.display();
        
    }

}
