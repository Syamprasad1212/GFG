class myStack {
    int top,n;
    ArrayList<Integer>st;
    public myStack(int n) {
        // Define Data Structures
             this.top=-1;
             this.n=n;
             st=new ArrayList<>();
    }

    public boolean isEmpty() {
        // check if the stack is empty
        return top==-1;
    }

    public boolean isFull() {
        // check if the stack is full
        return top==n-1;
    }

    public void push(int x) {
        // Inserts x at the top of the stack
        if(top==n-1) return;
        
        st.add(x);
        top++;
        
    }

    public void pop() {
        // Removes an element from the top of the stack
        if(top==-1) return ;
        st.remove(top);
        top--;
    }

    public int peek() {
        // Returns the top element of the stack
        if(top==-1) return -1;
        return st.get(top);
    }
}
