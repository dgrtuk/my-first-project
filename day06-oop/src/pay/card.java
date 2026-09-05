package pay;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data//getter,setter和无参构造器
@AllArgsConstructor//有参构造器
@NoArgsConstructor//无参构造器

public class card {
    private String carid;
    private String name;
    private String number;
    private double money;


    public void consume(double money) {
        this.money -= money;
    }
    public void deposit(double money) {
        this.money += money;
    }
}
