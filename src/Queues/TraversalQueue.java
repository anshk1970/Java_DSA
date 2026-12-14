package Queues;

import java.util.LinkedList;
import java.util.Queue;

public class TraversalQueue {
    private static void display(Queue<Integer> q){
        int n = q.size();
        for(int i = 1;i<=n;i++){
            System.out.print(q.peek()+" ");
            q.add(q.remove());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10); q.add(20); q.add(30); q.add(40);
        q.add(50); q.add(60);

        display(q);
        addAtIndex(q,2,77);
        display(q);
        remove(q,2);
        display(q);
        Peek(q,2);
        display(q);


    }

    private static void addAtIndex(Queue<Integer> q,int idx, int val) {
        if(idx<0 || idx> q.size()){
            System.out.println("Invalid Index");
            return;
        }
        int n = q.size();
        if(idx<n) {
            for (int i = 1; i <= idx; i++) {
                q.add(q.remove());
            }
        }
        q.add(val);
        for(int i =1;i<=n-idx;i++){
            q.add(q.remove());
        }
    }
    private static void remove(Queue<Integer> q, int idx){
        int n = q.size();
        for(int i = 1;i<=idx;i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i =1;i<n-idx;i++){
            q.add(q.remove());
        }

    }
    private static void Peek(Queue<Integer> q, int idx){
        int n = q.size();
        for(int i = 1;i<=idx;i++){
            q.add(q.remove());
        }
        System.out.println(q.peek());

        for(int i =1;i<=n-idx;i++){
            q.add(q.remove());
        }

    }

}
