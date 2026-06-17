// import java.util.Scanner;
// class Test{
//     public static void main(String args[]){
//         int i;
//         int n=10;
//         for(i=1;i<=n;i=i+2){
//             System.out.println(i);
//         }
//     }

// }


// import java.util.Scanner;
// class Test{
//     public static void main(String args[]){
//         int i;
//         int n=30;
//         int sum=0;
//         for(i=1;i<=n;i++){
//             // System.out.println(i);
//             if(i%2==0){
//                 sum=sum+i;
//             }
//         }
//         System.out.println("total is:" + sum);
//     }

// }

// import java.util.Scanner;

// class Test {
//     public static void main(String args[]) {

//         int num, i;
//         int sum = 0;

//         Scanner sc = new Scanner(System.in);

//         for(i = 1; i <= 10; i++) {
//             System.out.println("Enter num:");
//             num = sc.nextInt();

//             if(num > 0) {
//                 break;
//             }

//             sum = sum + num;
//         }

//         System.out.println("Sum = " + sum);
//     }
// }


import java.util.Scanner;
class Test{
    public static void main(String args[]){
        int i=1;
        int num;
        Scanner sc=new Scanner(System.in) ;
        System.out.println("enter num");
        num=sc.nextInt();
        while(i<=num){
        
            if(num%i==0){
                System.out.println(i);
            }
            i++;

        }
    }
}