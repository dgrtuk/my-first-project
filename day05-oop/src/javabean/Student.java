package javabean;

public class Student {
    private String name;
    private double chinese;
    private double math;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getChinese() {
        return chinese;
    }

    public void setChinese(double chinese) {
        this.chinese = chinese;
    }

    public double getMath() {
        return math;
    }

    public void setMath(double math) {
        this.math = math;
    }
    public Student() {

    }

    public Student(String name, double math,double chinese) {
        this.name = name;
        this.math = math;
        this.chinese=chinese;
    }
}
