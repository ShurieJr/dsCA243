package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    static void main() {
        // A queue processes elements in FIFO order: the first value added is at the head.
        Queue<Integer> marks = new LinkedList<>();
        // Both add and offer append values to the tail; offer is generally safer for bounded queues.
        marks.add(90);
        marks.offer(80);
        marks.offer(70);
        // peek reads the head without removing it; element does the same but throws if the queue is empty.
        System.out.println("first element: " + marks.peek());
        System.out.println("first element: " + marks.element());
        // remove and poll both remove the head; remove throws if empty, while poll returns null.
        System.out.println("removed: " + marks.remove());
        System.out.println("removed: " + marks.poll());
        // The remaining queue contains the last value, 70.
        System.out.println("Marks: " + marks);
    }
}
