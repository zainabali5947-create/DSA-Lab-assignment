public class DLL2 {
    public static class Node{
        int value;
        Node next;
        Node prev;

        Node(int value){
            this.value = value;
        }
    }

    public static void Display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void DisplayReverse(Node head){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        while(temp!=null){
            System.out.print(temp.value+" ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void DisRan(Node random){
        Node temp = random;
        while(temp.prev!=null){
            temp = temp.prev;
        }
        while(temp!=null){
            System.out.print(temp.value+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static Node insertAtHead(Node head, int x){
        Node t = new Node(x);
        t.next = head;
        head.prev = t;
        t.prev = null;
        head = t;
        return head;
    }

    public static Node insertAtTail(Node tail, int x){
        Node t = new Node(x);
        t.prev = tail;
        tail.next = t;
        t.next = null;
        tail = t;
        return tail;
    }

    public static void InsertAtUKTail(Node head, int x){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        Node t = new Node(x);
        t.prev = temp;
        temp.next = t;
    }

    public static void InsertAtIDX(Node head, int index, int x){
        Node s = head;
        for(int i=1; i<=index-1; i++){
            s = s.next;
        }
        Node r = s.next;
        Node t = new Node(x);
        s.next = t;
        r.prev = t;
        t.next = r;
        t.prev = s;
    }

    public static void DLTHead(Node head){
        head = head.next;
        head.prev = null;
    }

    public static void DLTTail(Node tail){
        tail = tail.prev;
        tail.next = null;
    }

    public static void DLTatUKTail(Node head){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        //temp tail pe agaya hai
        temp = temp.prev;
        temp.next = null;
    }

    public static void main(String[] args){
        Node a = new Node(2); //0
        Node b = new Node(4); //1
        Node c = new Node(6); //2
        Node d = new Node(8); //3
        Node e = new Node(10); //4
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;
        Node newNode1 = insertAtHead(a, 10);
        Node newNode2 = insertAtHead(a, 20);
        Node newTNode1 = insertAtTail(e, 30);
        Node newTNode2 = insertAtTail(e, 40);
        Node newTNode3 = insertAtTail(e, 5);
        Node newTNode4 = insertAtTail(e, 50);
        System.out.println("DLL: ");
        Display(newNode1);
        System.out.println("DLL in reverse: ");
        DisplayReverse(newTNode4);
        DLTHead(newNode1);
        DLTTail(newTNode4);
        Display(newNode1);
    }
}
