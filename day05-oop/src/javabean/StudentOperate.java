package javabean;

public class StudentOperate {
    private Student s;
    public StudentOperate(Student s) {//含参构造器传递参数
        this.s = s;
    }
    public void allscore(){
        System.out.println(s.getMath()+s.getChinese());
    }
    public void  averagescore(){
        System.out.println((s.getMath()+s.getChinese())/2);
    }

}
