package Queues;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseAQueue {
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
        q.add(10); q.add(20);
        q.add(30); q.add(40);
        q.add(50);
        reverseQueue(q);
        display(q);
        reverseFirstK(q,3);
        display(q);

    }
    public static void reverseQueue(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        while(q.size()>0){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
    }
    public static void reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer> st = new Stack<>();
        if (q == null || k <= 0 || k > q.size()) {
            System.out.println("ERROR");
        }
        int n = q.size();
        for(int i =1;i<=k;i++){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        for(int i =1;i<=n-k;i++){
            q.add(q.remove());
        }

    }
}
