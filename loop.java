import java.util.Scanner;
class loop{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int sum=0;
        int rem;
        int num=500;
        System.out.println("Enter last digit:");
        int d=sc.nextInt();
        while(num>0){
            rem=num%10;
            if(d==rem){
                sum=sum+num;
            }
            num=num-1;
        }
        System.out.println("sum:" +sum);
           }
}