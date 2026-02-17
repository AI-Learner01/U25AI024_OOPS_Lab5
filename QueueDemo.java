import java.util.Scanner;

interface QueueImpl {
    void insert(int value) throws QueueofEx;
    int delete() throws Queueufex;
    void display();
}

class QueueofEx extends Exception {
    public QueueofEx(String msg) {
        super(msg);
    }
}

class Queueufex extends Exception {
    public Queueufex(String msg) {
        super(msg);
    }
}

class QueueDemo implements QueueImpl {

    int[] queue = new int[10];
    int front = 0;
    int rear = -1;
    int count = 0;

    public void insert(int value) throws QueueofEx {
        if (count == 10) {
            throw new QueueofEx("Queue Overflow");
        }
        rear = (rear + 1) % 10;
        queue[rear] = value;
        count++;
    }

    public int delete() throws Queueufex {
        if (count == 0) {
            throw new Queueufex("Queue Underflow");
        }
        int value = queue[front];
        front = (front + 1) % 10;
        count--;
        return value;
    }

    public void display() {
        if (count == 0) {
            System.out.println("Queue is empty");
            return;
        }
        int index = front;
        for (int i = 0; i < count; i++) {
            System.out.print(queue[index] + " ");
            index = (index + 1) % 10;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QueueDemo q = new QueueDemo();
        int choice;

        while (true) {
            System.out.println("1.Insert 2.Delete 3.Display 4.Exit");
            choice = sc.nextInt();

            if (choice == 1) {
                try {
                    int value = sc.nextInt();
                    q.insert(value);
                } catch (QueueofEx e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice == 2) {
                try {
                    q.delete();
                } catch (Queueufex e) {
                    System.out.println(e.getMessage());
                }
            } else if (choice == 3) {
                q.display();
            } else if (choice == 4) {
                break;
            }
        }
    }
}
