class myQueue {

    // Constructor
    int f=-1,r=0,count=0,n;
    ArrayList<Integer>q;
    public myQueue(int n) {
        // Define Data Structures
        this.n=n;
        q=new ArrayList<>();
    }

    public boolean isEmpty() {
        // Check if queue is empty
        return f==-1;
    }

    public boolean isFull() {
        // Check if queue is full
        return r==n;
    }

    public void enqueue(int x) {
        // Enqueue
        if(r==n) return;
        if(f==-1) f=0;
        q.add(x);
        r++;
        
    }

    public void dequeue() {
        // Dequeue
        if(f==-1) return;
        q.remove(0);
        r--;
        if(r==0){
            f=-1;
        }
    }

    public int getFront() {
        // Get front element
        if(f==-1) return -1;
        return q.get(0);
    }

    public int getRear() {
        // Get last element
        if(r==0) return -1;
        
        return q.get(r-1);
    }
}





/*Implement a Queue using an Array, where the size of the array, n is given.
The Queue must support the following operations:

(i) enqueue(x): Insert an element x at the rear of the queue.
(ii) dequeue(): Remove the element from the front of the queue.
(iii) getFront(): Return front element if not empty, else -1.
(iv) getRear(): Return rear element if not empty, else -1.
(v) isEmpty(): Return true if the queue is empty else return false.
(vi) isFull(): Return true if the queue is full else return false.

There will be a sequence of queries queries[][]. The queries are represented in numeric form:

1 x : Call enqueue(x)
2: Call dequeue()
3: Call getFront()
4: Call getRear()
5: Call isEmpty()
6: Call isFull()
You just have to implement the functions enqueue, dequeue, getFront, getRear, isEmpty and isFull and the driver code will handle the output.

Examples:

Input: n = 3, queries[][] = [[1, 5], [1, 3], [1, 4], [3], [2], [5], [4]]
Output: [5, false, 4]
Explanation: Queries on queue are as follows:
enqueue(5): Insert 5 at the rear of the queue.
enqueue(3): Insert 3 at the rear of the queue.
enqueue(4): Insert 4 at the rear of the queue.
getFront(): Return the front element i.e 5.
dequeue(): Remove the front element 5 from the queue.
isEmpty(): Return false as the queue is not empty.
getRear(): Return the rear element i.e 4.
Input: n = 2, queries[][] = [[4], [1, 3], [1, 7], [6]]
Output: [-1, true]
Explanation: Queries on queue are as follows:
getRear(): As the queue is empty return -1.
enqueue(3): Insert 3 at the rear of the queue.
enqueue(7): Insert 7 at the rear of the queue.
isFull(): Return true as the queue is full i.e containing 2 elements.
Constraints:

1 ≤ n, queries.size() ≤ 103
1 ≤ queries[i].size() ≤ 2
0 ≤ x ≤ 105*/
