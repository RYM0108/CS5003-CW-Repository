public class Queue {
    
    // Inner Node class built from scratch
    private class Node {
        Activity data;
        Node next;

        Node(Activity data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;
    private static final int MAX_LIMIT = 4;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // Enqueue: Add new activity to the rear, drop oldest from front if > 4
    public void enqueue(Activity activity) {
        Node newNode = new Node(activity);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;

        // Automatically remove the oldest activity if size exceeds 4
        if (size > MAX_LIMIT) {
            dequeue();
        }
    }

    // Dequeue: Remove and return the oldest activity from the front
    public Activity dequeue() {
        if (front == null) {
            return null;
        }
        Activity removedData = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        size--;
        return removedData;
    }

    // Get activity at a specific index (needed for F5 sorting & display)
    public Activity get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        Node current = front;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
