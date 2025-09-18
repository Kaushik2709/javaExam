class Stack {
    private int[] arr;
    private int top;
    private int capacity;

    public Stack(int size){
        arr = new int[size];
        top = -1;
        capacity =size;

    }

    public void push(int x){
        if (top == capacity -1) {
            System.out.println("Stack overflow");
            return;
        }
        arr[++top] = x;
        System.out.println("Pushed: "+x);
    }
    public int pop(){
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top--];
    }
    public boolean isEmpty(){
        return top == -1;
    }


}

public class Stacks {
    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Poped element from stack: "+stack.pop());

        System.out.println("Is stack empty?"+ stack.isEmpty());
    }
    
}

