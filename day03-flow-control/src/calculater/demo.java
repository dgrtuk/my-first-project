package calculater;
import java.util.Scanner;
public class demo {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字");
        double m=sc.nextDouble();
        System.out.println("请输入第二个数字");
        double n=sc.nextDouble();
        System.out.println("请输入运算符");
        String k=sc.next();
       // cale(m,n,k);
        double result=cale(m,n,k);
        System.out.println(result);

    }
    public static double cale(double m,double n,String k){
        double result=0;

        switch(k){
            case "+":
              result=m+n;
                //System.out.println(m+n);
                break;
            case"-":
                result=m-n;
                break;
            case"*":
                 result=m*n;

            break;
            case"/":
                    if(n==0) {
                        System.out.println("除数不为零");
                    }
                    else
                    result=m/n;
            break;
            default:
                System.out.println("运算符有误");

        }
       return result;


    }
}
