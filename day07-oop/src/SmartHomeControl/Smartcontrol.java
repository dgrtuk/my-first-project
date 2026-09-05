package SmartHomeControl;

public class Smartcontrol {
    public static final Smartcontrol smartcontrol=new Smartcontrol();
    private Smartcontrol() {}
    public static Smartcontrol getInstance() {
        return smartcontrol;
    }
    public  void control(JD jds[]) {
        for (int i = 0; i < jds.length; i++) {
            JD jd = jds[i];
            System.out.println((i+1)+jd.getName()+"状态是"+(jd.isStatus() ?"开":"关"));
        }
    }
    public  void run(JD jd) {
        jd.press();
        System.out.println("已执行操作");
        System.out.println(jd.getName()+"状态变为"+(jd.isStatus()?"开":"关"));
    }
}
