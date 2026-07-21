package gass;

import java.util.Random;
import java.util.Scanner;

public class gassdemo {
    static void main(String[] args) {

        gass();
    }
    public static void gass(){
        System.out.println("star");

        Random r=new Random();
        int a=r.nextInt(100)+1;
        while(true){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            if(a==n){
                System.out.println("yes");
                break;}
                else if(a>n){
                    System.out.println("太小了");

                }
                    else{
                        System.out.println("太大了");

                        }

                    }
                }
            }





