package objectdemo;

public class score {
    String name;
    double languge;
    double math;
    public void printscore(){
        System.out.println(name+"成绩"+(languge+math));
    }
    public void printaverage(){
        System.out.println(name+"平均成绩"+(languge+math)/2);
    }

}
