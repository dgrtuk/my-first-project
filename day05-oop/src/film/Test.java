package film;

public class Test {
    static void main(String[] args) {
        Movie m1[] = new Movie[5];
       m1[0]=new Movie("k",1,9.8,"k1");
       m1[1]=new Movie("a",2,9.8,"k2");
       m1[2]=new Movie("b",3,9.8,"k3");
       m1[3]=new Movie("c",4,9.8,"k4");
       m1[4]=new Movie("d",5,9.8,"k5");
       Moviesoperator mo = new Moviesoperator(m1);
       mo.printall();
       mo.search();

    }
}
