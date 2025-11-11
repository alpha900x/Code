import java.util.Scanner;
class  Queue{
  private String[] events;
  private int size;
  private int rear;
  private int front;  
   public Queue(int size) {
        this.size = size;
        rear = -1;
        front = 0;
        events = new String[size];
      }
    
   public boolean isFull() {
        return rear == size - 1;
    }

   public boolean isEmpty() {    
        return front>rear;
   }
   
   public void AddEvent(String x) {
        if (isFull()) {
            System.out.println("Queue full. Cannot add event " + x);
            return;
        }
        events[++rear] = x;
        System.out.println("Event " + x + " has been added");
    }
    
   public String ProcessEvent() {
        if (isEmpty()) {
            System.out.println("No event present to process.");
            return "\0"; 
        }
        String deq = events[front++];
        System.out.println("Event "+deq+" processed");
        return deq;
        
    }
    
    public String peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty.");
            return "\0";  
        }
        return events[front];
    } 
    
    public void CancelEvent(String event){
        if(isEmpty()){
        System.out.println("Event Queue is Empty!");
        return;
        }
        
        int index = -1;
        for(int i = front;i <=rear;i++){
         if (events[i].equals(event)){
          index = i;
           }
        }
        
        if (index==-1){
          System.out.println("Event not found in queue.");
          return;
           }
        
        for(int i = index;i<rear;i++){
        events[i]=events[i+1];
        }   
        rear--;
        System.out.println("Event '" + event + "' has been canceled.");
    }
    
     public void DisplayEvents() {
        if (isEmpty()) {
            System.out.println("No events present to display.");
            return;
        }
        System.out.println("All events in the queue:");
        for (int i = front;i<=rear;i++)
        {
         System.out.println(events[i]);
        }
    } 
    
     public static void main(String[] args){
        Queue q = new Queue(100);
        Scanner sc = new Scanner(System.in);
        while(true){
            
       System.out.println("Choose an Option(1-5)");
       System.out.println("1.Add an Event");
       System.out.println("2.Process longest waiting Event");
       System.out.println("3.Display pending events");
       System.out.println("4.Cancel event");
       System.out.println("5.Exit");
    
       int choice = sc.nextInt();
       sc.nextLine();
     
       switch (choice){
        case 1:
            System.out.print("Enter new event name:");
            String event = sc.nextLine();
            q.AddEvent(event);
            break;
        case 2:
            q.ProcessEvent();
            break;
        case 3:
            q.DisplayEvents();
            break;
        case 4:
            System.out.print("Enter event to cancel:");
            event = sc.next();
            q.CancelEvent(event);
            break;   
        case 5:
            System.out.println("Exiting Editor");
            sc.close();
            return;
        default:
            System.out.println("Enter Valid Choice");
        }
      }
        
    }
  
}                                                                                                                                   