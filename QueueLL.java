package Queues;

public class QueueLL {
    public static class Node{
        Node next;
        int value;
        Node(int value){
            this.value = value;
        }
    }
    public static class Queue{
        Node head;
        Node tail;
        int size = 0;

        public void Insert(int x){
            Node temp = new Node(x);
            if(size==0){
                head = tail = temp;
            }
            else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        public int Remove(){
            if(size==0){
                System.out.println("Queue Empty!");
                return -1;
            }
            else{
                int x = head.value;
                head = head.next;
                size--;
                return x;
            }
        }
        public int Peek(){
            if(size==0){
                System.out.println("Queue Empty");
                return -1;
            }
            else{
                return head.value;
            }
        }
        public void Display(){
            if(size==0){
                System.out.println("Queue Empty");
            }
            Node temp = head;
            while(temp!=null) {
                System.out.print(temp.value + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Queue q = new Queue();
        q.Insert(1);
        q.Insert(3);
        q.Insert(5);
        q.Insert(7);
        q.Insert(9);
        q.Display();
        System.out.println(q.Remove());
        System.out.println(q.Peek());
    }
}
