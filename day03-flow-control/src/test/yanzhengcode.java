package test;

public class yanzhengcode {
    static void main(String[] args) {
        System.out.println(code(4));
        System.out.println(code(5));

    }
    public static String code(int n) {
        String code = " ";
        for (int i = 0; i < n; i++) {
            int a = (int) (Math.random() * 3);
            switch (a) {
                case 0:
                    int num = (int) (Math.random() * 10);
                    code += num;
                    break;
                case 1:
                    int num1 = (int) (Math.random() * 26 );
                    char ch=(char)(num1+65);
                    code+=ch;
                    break;
                case 2:
                    int num2 = (int) (Math.random() * 26);
                    char cn=(char)(num2+97);
                    code+=cn;
                    break;

            }

        }
        return code;
    }
    }

