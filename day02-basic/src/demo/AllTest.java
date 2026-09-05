package demo;

import java.util.Scanner;

public class AllTest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身高/m");
        double height=sc.nextDouble();
        System.out.println("请输入体重/kg");
        double weight=sc.nextDouble();
        System.out.println("请输入性别");
        String sex=sc.next();
        System.out.println("请输入年龄");
        int age=sc.nextInt();
        double BMI=cale(weight,height);
        System.out.println("BMI是"+BMI);
        double BMR=cale1(weight,height,age,sex);
        System.out.println("BMR是"+BMR);

    }
    public static double cale(double weight,double height){
        double bmi =weight/(height*height);
        return bmi;
    }
    public static double cale1(double weight,double height,int age,String sex){
        double bmr=0;//定义全局变量
        if("男".equals(sex)){
             bmr=88.362+(13.397*weight)+(4.799*height)-(5.677*age);
        }
        else{
             bmr=477.593+(9.247*weight)+(3.098*height)-(4.330*age);
        }
        return bmr;
    }

}
