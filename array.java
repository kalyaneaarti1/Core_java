import java.util.Scanner;
class array{
    public static void main(String args[]){
        // int [] arr={1,2,3,4,5};
        // for(int i=0;i<5;i++){
        //     System.out.print(arr[i]+" "); // ditect
        // }

        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.println("enter size:");
        int n=sc.nextInt();
        int [] arr=new int[n];
        
        System.out.println("enter elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count=count+1;
                }
            }
        }
        System.out.print("count:" +count);


        

    }
}