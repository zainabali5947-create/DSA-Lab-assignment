package Queues;

public class ArrayImp{
    public static class QA{
        int[] arr = new int[5];
        int f = -1;
        int r = -1;
        int size = 0;

        public void Add(int value){
            if(r==arr.length-1){
                System.out.println("Queue Full!");
            }
            if(f==-1){
                f = r = 0;
                arr[0] = value;
            }
            else{
                arr[r+1] = value;
                r++;
            }
            size++;
        }
        public void Display(){
            if(size==0){
                System.out.println("Queue Empty!");
            }
            else{
                for(int i=f; i<=r; i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
        public int Remove(){
            if(size==0){
                System.out.println("Queue Empty!");
            }
            int x = arr[f];
            f++;
            size--;
            return x;
        }
        public int Peek(){
            if(size==0){
                System.out.println("Queue Empty!");
            }
            int x = arr[f];
            return f;
        }
    }
    public static void main(String[] args) {
        QA qa = new QA();
        qa.Add(10);
        qa.Add(20);
        qa.Add(30);
        qa.Add(40);
        qa.Display();
        System.out.println(qa.Remove());
        qa.Display();
        System.out.println(qa.Peek());
    }
}