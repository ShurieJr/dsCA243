package Queues;

public class Main {
    static void main() {
        ArrayQueue<String> names = new ArrayQueue<>(3);
        names.enqueue("ali");
        names.enqueue("gedi");
        names.enqueue("hawa");
        names.enqueue("warsame");
        names.enqueue("mohamed");
        names.displayElements();

        System.out.println("removed: " + names.dequeue());
        System.out.println("first : " + names.first());
        System.out.println("size: " + names.size());
        System.out.println("empty: " + names.isEmpty());
    }
}
