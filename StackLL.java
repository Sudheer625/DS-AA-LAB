import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class StackLL {
    Node top;

    // Push
    void push(int data) {
        Node n = new Node(data);
        n.next = top;
        top = n;
        display();
    }

    // Pop
    void pop() {
        if (top == null)
            System.out.println("Stack Underflow");
        else {
            System.out.println("Deleted: " + top.data);
            top = top.next;
            display();
        }
    }

    // Peek
    void peek() {
        if (top == null)
            System.out.println("Stack Empty");
        else
            System.out.println("Top Element: " + top.data);
    }

    // Display
    void display() {
        if (top == null) {
            System.out.println("Stack Empty");
            return;
        }

        Node temp = top;
        System.out.print("Stack: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackLL s = new StackLL();
        int ch;

        do {
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1.Push");
            System.out.println("2.Pop");
            System.out.println("3.Peek");
            System.out.println("4.Display");
            System.out.println("5.Exit");
            System.out.print("Enter Choice: ");

            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Element: ");
                    s.push(sc.nextInt());
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    s.peek();
                    break;

                case 4:
                    s.display();
                    break;

                case 5:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (ch != 5);

        sc.close();
    }
}
