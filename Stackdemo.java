class Stack {
 private int[] Stack=new int[10]
 private int top=-1;

 //push operation
 void push(int value){
  if(top==9)
     System.out.println(Stack ovrerflow");
  else
     stack[++top]=value;
 
 }

 //pop operation
 int pop(){
   if(top==-1){
      System.out.println("Stack underflow:);
      return-1;
   }
   return Satck[top--];
 }

 //peek operation
 int peek(){
    if(top==-1)
       return-1;
    retuen Stack[top];
  }

  //display operation
  void display(){
   for(int i=top;i>=0;i--)
     System.out.print(Stack[i]+" ");
   System.out.println();
  }
}


public class Stackdemo {
  public Stack void main(String[] args) {
   
    Stack s=new stack();

    s.push(10);
    s.push(20); 
    s.push(30);
    s.push(40);
    
    System.out.print("Stack:");
    s.display();

    
  
    System.out.println("top element:"+s.peek());
   
    System.out.print.ln("popped:"+s.pop());
    System.out.print.ln("popped:"+s.pop());

    System.out.print("Stack after pop:");
    s.display();
  }
}
 