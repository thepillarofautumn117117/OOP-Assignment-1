public class Task2 {
    public static void main(String[] args){
        Stack s1 = new Stack();
        for(int i = 10; i <= 100; i += 10){
            s1.push(i);
        }
        s1.printStack();
        s1.push(15);
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.printStack();
    }
}
class Stack{
    int[] stack = new int[10];
    int tos;
    Stack(){
        this.tos = -1;
    }
    void push(int i){
        if(tos >= 9){
            System.out.println("Stack Overflow!");
        }
        else{
            stack[++tos] = i;
        }
    }
    int pop(){
        if(tos < 0 ){
            System.out.println("Stack Underflow!");
            return 0;
        }
        else{
            return stack[tos--];
        }
    }
    void printStack() {
        System.out.println();
        if(tos==-1){
            System.out.println("Stack is empty");
        }
        for(int i = 0; i <= tos; i++){
            System.out.print(stack[0] + " ");
        }
    }
}
