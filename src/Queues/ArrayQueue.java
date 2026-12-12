package Queues;

public class ArrayQueue<T> {
    private int front, rear, count;
    private static final int DEFAULT_CAPACITY = 2;
    private T[] queue;  //array ..

    public ArrayQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) new Object[initialCapacity];
    }

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    //OPERATIONS --
    //enqueue
    public void enqueue(T element) {
        if (isFull())
            expandCapacity();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    //expand capacity
    private void expandCapacity() {
        T[] larger = (T[]) new Object[queue.length * 2];
        for (int i = 0; i < count; i++) {
            larger[i] = queue[front];
            front = (front + 1) % queue.length;
        }
        //reset
        front = 0;
        rear = count;
        queue = larger;
        System.out.println("expanded!");
    }

    //dequeue
    public T dequeue(){
        if(isEmpty()){
            System.out.println("Queue is Empty!");
            return null;
        }
        T removedElement = queue[front];
        queue[front] = null;
        front = (front+1) % queue.length;
        count--;
        return removedElement;
    }

    //isEmpty
    public boolean isEmpty() {
        return count == 0;
    }

    //size
    public int size() {
        return count;
    }

    //display elements
    public void displayElements(){
        if(isEmpty()){
            System.out.println("Queue is Empty!");
            return ;
        }
        int index = front;
        for(int i=0; i < count; i++){
            System.out.println(queue[index]);
            index = (index + 1) % queue.length;
        }
    }
    //isFull
    public boolean isFull() {
        return count == queue.length;
    }

    //first element
    public T first(){
        if(isEmpty()){
            System.out.println("Queue is Empty!");
            return null;
        }
        return queue[front];
    }
}
