import java.util.Scanner;

class CNode {
    int data;
    CNode next;

    CNode(int data) {
        this.data = data;
    }
}

public class CircularLinkedList {
    CNode head = null;

    // Insert at Beginning
    void insertBeg(int data) {
        CNode n = new CNode(data);

        if (head == null) {
            head = n;
            n.next = head;
        } else {
            CNode last = head;
            while (last.next != head)
                last = last.next;

            n.next = head;
            last.next = n;
            head = n;
        }
        display();
    }

    // Insert at End
    void insertEnd(int data) {
        CNode n = new CNode(data);

        if (head == null) {
            head = n;
            n.next = head;
        } else {
            CNode temp = head;
            while (temp.next != head)
                temp = temp.next;

            temp.next = n;
            n.next = head;
        }
        display();
    }

    // Insert at Position
    void insertPos(int data, int pos) {
        if (pos == 1) {
            insertBeg(data);
            return;
        }

        CNode n = new CNode(data);
        CNode temp = head;

        for (int i = 1; i < pos - 1 && temp.next != head; i++)
            temp = temp.next;

        n.next = temp.next;
        temp.next = n;

        display();
    }

    // Delete at Beginning
    void deleteBeg() {
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        if (head.next == head) {
            head = null;
        } else {
            CNode last = head;
            while (last.next != head)
                last = last.next;

            head = head.next;
            last.next = head;
        }

        display();
    }

    // Delete at End
    void deleteEnd() {
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        if (head.next == head) {
            head = null;
        } else {
            CNode temp = head;
            while (temp.next.next != head)
                temp = temp.next;

            temp.next = head;
        }

        display();
    }

    // Delete at Position
    void deletePos(int pos) {
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        if (pos == 1) {
            deleteBeg();
            return;
        }

        CNode temp = head;
        for (int i = 1; i < pos - 1 && temp.next != head; i++)
            temp = temp.next;

        if (temp.next != head)
            temp.next = temp.next.next;

        display();
    }

    // Search
    void search(int key) {
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        CNode temp = head;
        int pos = 1;

        do {
            if (temp.data == key) {
                System.out.println("Found at Position " + pos);
                return;
            }
            temp = temp.next;
            pos++;
        } while (temp != head);

        System.out.println("Not Found");
    }

    // Sort
    void sort() {
        if (head == null)
            return;

        for (CNode i = head; i.next != head; i = i.next) {
            for (CNode j = i.next; j != head; j = j.next) {
                if (i.data > j.data) {
                    int t = i.data;
                    i.data = j.data;
                    j.data = t;
                }
            }
        }

        System.out.println("After Sorting:");
        display();
    }

    // Display
    void display() {
        if (head == null) {
            System.out.println("List Empty");
            return;
        }

        CNode temp = head;

        System.out.print("List: ");
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularLinkedList list = new CircularLinkedList();

        int ch;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Insert Beginning");
            System.out.println("2. Insert End");
            System.out.println("3. Insert Position");
            System.out.println("4. Delete Beginning");
            System.out.println("5. Delete End");
            System.out.println("6. Delete Position");
            System.out.println("7. Search");
            System.out.println("8. Sort");
            System.out.println("9. Display");
            System.out.println("10. Exit");
            System.out.print("Enter Choice: ");

            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Data: ");
                    list.insertBeg(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter Data: ");
                    list.insertEnd(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Data: ");
                    int data = sc.nextInt();
                    System.out.print("Enter Position: ");
                    int pos = sc.nextInt();
                    list.insertPos(data, pos);
                    break;

                case 4:
                    list.deleteBeg();
                    break;

                case 5:
                    list.deleteEnd();
                    break;

                case 6:
                    System.out.print("Enter Position: ");
                    list.deletePos(sc.nextInt());
                    break;

                case 7:
                    System.out.print("Enter Element to Search: ");
                    list.search(sc.nextInt());
                    break;

                case 8:
                    list.sort();
                    break;

                case 9:
                    list.display();
                    break;

                case 10:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (ch != 10);

        sc.close();
    }
}
