public class Main {

    public static void main(String[] args) {
        Queue q = new Queue(4);

        q.enqueue(10);
        q.enqueue(20);
        q.dequeue();
        q.enqueue(30);
        q.enqueue(40);

        q.display();
    }

}