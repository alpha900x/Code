import java.util.Scanner;

class Node{
    int data;
    Node left,right;
    
    public Node(int data){
     this.data=data;
     left=null;
     right=null;
    }
}

public class BinarySearchTree
{
  static Node root = null;
  
  static Node insert(Node root,int data){
      if (root==null){
        root = new Node(data);
        return root;
        }
      if (data<root.data){
        root.left=insert(root.left,data);
        }  
      else if (data>root.data){
        root.right=insert(root.right,data);
        }  
      else{ 
        System.out.println("Duplicate value entered!");
        } 
    return root;
  }
    
  static boolean search(Node root,int data){
      if(root==null){
       return false; 
        }
      if(root.data==data){
        return true;
        }   
      else if(root.data>data){
        return search(root.left,data);
        }  
      else {
        return search(root.right,data);
        }    
  }
  
  static Node findMin(Node root){
    if (root==null){
     return null;
    }   
     while(root.left!=null){
        root=root.left;
     }
     return root;   
     
    }
  
  static Node delete(Node root,int data){
      if(root==null){
       System.out.println("Node Not Found");  
       return null; 
        }
      if (data<root.data){
        root.left = delete(root.left,data);
        } 
      else if (data>root.data){
        root.right = delete(root.right,data);
        } 
      else {
        if(root.left!=null && root.right!=null){
        Node temp = findMin(root.right);
        root.data = temp.data;
        root.right = delete(root.right,temp.data);
         }
        else{
          if(root.left==null){
            root = root.right;
            }
            else if(root.right==null){
            root = root.left;
             }
          System.out.println("Node " + data + " deleted successfully!");   
         } 
        } 
      return root;
  }
  
  static void preorder(Node root){
    if (root!=null){
      System.out.print(root.data+" ");
      preorder(root.left);
      preorder(root.right);
     }
    }
   
  static void inorder(Node root){
    if (root!=null){
      inorder(root.left);
      System.out.print(root.data+" ");
      inorder(root.right);
     }
    } 
    
  static void postorder(Node root){
    if (root!=null){
      postorder(root.left);
      postorder(root.right);
      System.out.print(root.data+" ");
     }
    } 
    
  static void display(Node root,int space){
    int count = 5;
    if (root==null){
     return;
    }
    space+=count;
    
    display(root.right,space);
    
    System.out.println();
    for(int i = count; i < space;i++){
     System.out.print(" ");
    }
    System.out.println(root.data);
    
    display(root.left,space);
    }  
  
  public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int choice,n,data;
         
         while(true){
            System.out.println("\n1. Insertion in Binary Search Tree");
            System.out.println("2. Delete Node in Binary Search Tree");
            System.out.println("3. Search Node in Binary Search Tree");
            System.out.println("4. Preorder Traversal of Binary Search Tree");
            System.out.println("5. Inorder Traversal of Binary Search Tree");
            System.out.println("6. Postorder Traversal of Binary Search Tree");
            System.out.println("7. Display Binary Search Tree"); // <-- Added display option
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            
            switch(choice){
                case 1:
                    System.out.println("Enter elements to insert");
                    n = sc.nextInt();
                    System.out.println("Enter "+n+" elements");
                    for(int i = 0; i<n;i++){
                     data = sc.nextInt();
                     root = insert(root,data);
                    }
                    break;
                case 2:
                     System.out.println("Enter element to delete");
                     data = sc.nextInt();
                     root = delete(root,data);
                     break;
                case 3:
                    System.out.print("Enter element to search: ");
                    data = sc.nextInt();
                    if (search(root, data))
                        System.out.println(data + " found in the tree.");
                    else
                        System.out.println(data + " not found in the tree.");
                    break;
                case 4:
                    System.out.println("Preorder Traversal:");
                    preorder(root);
                    System.out.println();
                    break;
                case 5:
                    System.out.println("Inorder Traversal:");
                    inorder(root);
                    System.out.println();
                    break;
                case 6:
                    System.out.println("Postorder Traversal:");
                    postorder(root);
                    System.out.println();
                    break;   
                case 7:
                    System.out.println("Binary Search Tree Structure:");
                    display(root, 0);
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Enter a valid choice!");
                    break;
            }
        }
    }
}