package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
      SinglyLinkedList<String>  slist=new SinglyLinkedList<String>();
         slist.addLast("Alaa");
        slist.addFirst("Renad");
        slist.removeFirst();
        slist.addLast("Reem");
        slist.addLast("Somaya");
        slist.addFirst("Sameera");
        slist.removeLast();

        slist.display();
       // slist.removeFirst();



    }
}
