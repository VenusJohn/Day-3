import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int no=sc.nextInt();
     int c=1;
    for(int i=0;i<no;i++)
    {
      for(int s=i;s<=no;s++){
        System.out.print(" ");
      }
      for (int j=0;j<=i;j++)
      {
        if(j==0){
           c=1;
        }
        else
        {
           c=c*(i-j+1)/j;
         }
      System.out.print(c+" ");
      }        
        System.out.println();
      }

    } 
  }
