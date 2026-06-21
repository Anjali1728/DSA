import java.util.*;

public class BinaryTreeTraversal {
    static class Node{
        int data ;
        Node left;
        Node right;
        Node(int val){
            this.data=val;
        }
    }
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter no of  nodes :");
        int n= sc.nextInt();
        Node root=null;
        System.out.println("Enter values : ");
        for(int i=0;i<n;i++){
           root= InsertNode(root,sc.nextInt());
        }
        System.out.println("Inorder  :");
        Inorder(root);
        System.out.println();
        System.out.println("Preorder : ");
        preorder(root);
        System.out.println();
        System.out.println("PostOrder : ");
        postorder(root);
        System.out.println();

        int h=height(root);
        System.out.println("Height of binary tree is : "+ h);
        sc.close();


    }
    static void Inorder(Node root){
        if (root!=null){
            Inorder(root.left);
            System.out.print(root.data + "-> ");
            Inorder(root.right);
        }

    }
    static void preorder(Node root){
        if(root!=null){
            System.out.print(root.data+"->");
            preorder(root.left);
            preorder(root.right);

        }
    }
    static void postorder(Node root){
        if(root!=null){ 
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+"->");
        }   
    }
    static Node InsertNode(Node root,int data){
        if(root==null){ return new Node(data); }
        else if (data<root.data){ root.left= InsertNode(root.left,data);}
        else if(data>root.data){ root.right=InsertNode(root.right,data);}
        return root;

    }
    static int height( Node root){
        if (root==null){ return 0;}
        return Math.max(height(root.left),height(root.right))+1;
    } 
}
