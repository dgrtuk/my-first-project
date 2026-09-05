package objectdemo;

public class scoredemo {
    public static void main(String[] args) {
        score s1=new score();
        score s2=new score();
        s1.name="波妞";
        s1.languge=100;
        s1.math=90;
        s2.name="波仔";
        s2.languge=95;
        s2.math=98;
        s1.printscore();
        s2.printscore();
        s1.printaverage();
        s2.printaverage();
    }
       /* double  d1=s1.math;
        double c1=s1.languge;
        double  c2=s2.languge;
        double d2=s2.math;
        cale(c1,c2,d1,d2);
        cale(s1.languge,s1.math,s2.languge,s2.math);
    }
    public static void cale(double c1,double d1,double c2,double d2){
        double score1=d1+c1;
        double score2=score1/2;
        double score3=d2+c2;
        double score4=score3/2;
        System.out.println("波妞成绩"+score1+"平均成绩"+score2);
        System.out.println("波仔成绩"+score3+"平均成绩"+score4);
    }*/

}
