public class Queue {
    private int[] arr;
    private int front, rear, size, capacity;


    public Queue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }


    public boolean isFull() {
        return size == capacity;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        arr[rear] = data;
        rear++;
        size++;
        System.out.println(data + " enqueued.");
    }


    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int fData = arr[front];
        front++;
        size--;
        System.out.println(fData + " dequeued.");
        return fData;
    }


    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

}
