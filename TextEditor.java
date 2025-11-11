import java.util.Scanner;
class MyStack{
 String[] stack;
 int top;
 public MyStack(int size){
     stack = new String[size];
     top = -1;
 }

 public boolean isEmpty(){
     if (top==-1){
      return true;
    }
     return false;
 }
 
 public boolean isFull(){
     if (top==stack.length-1){
      return true;
    }
     return false;
 }
 
 public void push(String x){
     top++;
     stack[top]=x;
 }
 
 public String pop(){
     String string= stack[top];
     top--;
     return string; 
 }
}
public class TextEditor
{
  String document = "";
  MyStack undoStack = new MyStack(100);
  MyStack redoStack = new MyStack(100);
  
  public void makeChange(String text){
    undoStack.push(document);
    document+=text;
    System.out.println("Changes made!");
    }
   
  public void undo(){
     if (undoStack.isEmpty()){
     System.out.println("Nothing to undo!");
     return;
    }  
    redoStack.push(document);
    document = undoStack.pop();
    System.out.println("Undo Performed!");  
    }  
  
  public void redo(){
       if (redoStack.isEmpty()){
     System.out.println("Nothing to redo!");
     return;
    }
    undoStack.push(document);
    document = redoStack.pop();
    System.out.println("Redo Performed!");  
    }  
    
  public void display(){
      System.out.println(document);
  }
  
  public static void main(String[] args){
    TextEditor te = new TextEditor();
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter text in doucment:");
    String text = sc.next();
    te.document = text;
    
    while(true){
    System.out.println("Select an option:");
    System.out.println("1.Perform Undo");
    System.out.println("2.Perform Redo");
    System.out.println("3.Make a change to document");
    System.out.println("4.Display document");
    System.out.println("5.Exit");
    int choice = sc.nextInt();
    switch(choice){
        case 1:
            te.undo();
            break;
        case 2:
            te.redo();
            break;
        case 3:
            System.out.println("Enter text:");
            text = sc.next();
            te.makeChange(text);
            break;
        case 4:
            te.display();
            break;
        case 5:
            System.out.println("Exiting...");
            return;
        default:
            System.out.println("Enter valid choice!");
       }
     }
   }
}