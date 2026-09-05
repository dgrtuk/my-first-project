package film;
import java.util.Arrays;
import  java.util.Scanner;
public class Moviesoperator {
    private Movie[] m1;

   /* @Override
    public String toString() {
        for (int i = 0; i < m1.length; i++) {
            return m1[0].getId() + m1[0].getTitle() + m1[0].getDirector() + m1[0].getScore();
        }

    }*/

    public Moviesoperator(Movie m1[]){
        this.m1=m1;
    }
    public void search() {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        for(int i=0;i<m1.length;i++){
            Movie m=m1[i];
            if(m.getId()==a){
               // System.out.println(m1[i]);
                System.out.println(m.getId()+"\t"+m.getScore()+m.getDirector()+m.getTitle());
                return;
            }
        }
        System.out.println("没有找到电影");
    }

    public void printall() {
        for(int i=0;i<m1.length;i++){
            Movie m=m1[i];
            //System.out.println(m.getId()+"\t"+m.getScore()+m.getDirector()+m.getTitle());
            System.out.println(m.toString());
        }
    }
}
