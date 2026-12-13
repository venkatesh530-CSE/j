package pr0ggg;
class stack {
	 int[] stack = new int[10];
	 int top = -1;
	 // Push operation
	 void push(int value) {
	 if (top == 9) {
	 System.out.println("Stack Overflow");
	 } else {
	 top++;
	 stack[top] = value;
	 System.out.println(value + " pushed into stack");
	 }
	 }
	 // Pop operation
	 void pop() {
	 if (top == -1) {
	 System.out.println("Stack Underflow");
	 } else {
	 System.out.println(stack[top] + " popped from stack");
	 top--;
	 }
	 }
	 // Peek operation
	 void peek() {
	 if (top == -1) {
	 System.out.println("Stack is empty");
	 } else {
	 System.out.println("Top element = " + stack[top]);
	 }
	 }
	 // Display operation
	 void display() {
	 if (top == -1) {
	 System.out.println("Stack is empty");
	 } else {
	 System.out.println("Stack elements:");
	 for (int i = top; i >= 0; i--) {
	 System.out.println(stack[i]);
	 }
	 }
	 }
	}
	public class Main {
	 public static void main(String[] args) {
	 stack s = new stack();
	 s.push(10);
	 s.push(20);
	 s.push(30);
	 s.push(40);
	 s.display();
	 s.peek();
	 s.pop();
	 s.display();
	 s.peek();
	 }
	}
