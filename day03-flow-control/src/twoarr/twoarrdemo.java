package twoarr;
import java.util.Scanner;
public class twoarrdemo {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入数字");
        int n=sc.nextInt();
        classroom(n);

    }
    public static void classroom(int n){
        int arr[][]=new int[n][n];
        int count=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               arr[i][j]= count;
               count++;
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
        System.out.println("==================================");
        System.out.println("乱序");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int index1=(int)(Math.random()*arr[i].length);
                int index2=(int)(Math.random()*arr[j].length);
                int temp=arr[index1][index2];
                arr[i][j]=arr[index1][index2];
                arr[index1][index2]=temp;
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }


    }
}
