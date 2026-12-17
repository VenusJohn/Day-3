import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int no=sc.nextInt();
    int a[]=new int [no];
    for(int i=0;i<no;i++){
      System.out.println("Enter:");
      a[i]=sc.nextInt();
    }
    for(int i=0;i<no;i++){
      System.out.println("elements are:" + a[i]);
    }

    } 
  }
