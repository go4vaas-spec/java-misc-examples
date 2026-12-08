package collections;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/** Queue (FIFO), Deque as stack (LIFO), PriorityQueue (min/max heap). */
public class QueueDequeExamples {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Task-1");
        queue.offer("Task-2");
        queue.offer("Task-3");
        System.out.println("Queue          : " + queue);
        System.out.println("peek           : " + queue.peek());
        System.out.println("poll           : " + queue.poll() + " -> " + queue);

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack (Deque)  : " + stack);
        System.out.println("pop            : " + stack.pop() + " -> " + stack);

        Deque<String> deque = new ArrayDeque<>();
        deque.offerFirst("B");
        deque.offerFirst("A");
        deque.offerLast("C");
        System.out.println("Deque          : " + deque + "  pollLast=" + deque.pollLast());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int n : new int[]{42, 7, 19, 3, 88}) {
            minHeap.offer(n);
            maxHeap.offer(n);
        }
        StringBuilder minOrder = new StringBuilder();
        while (!minHeap.isEmpty()) minOrder.append(minHeap.poll()).append(' ');
        StringBuilder maxOrder = new StringBuilder();
        while (!maxHeap.isEmpty()) maxOrder.append(maxHeap.poll()).append(' ');
        System.out.println("Min-heap order : " + minOrder.toString().trim());
        System.out.println("Max-heap order : " + maxOrder.toString().trim());
    }
}
