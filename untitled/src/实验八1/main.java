package 实验八1;

public class main {
    public static void main(String[] args){
        father a=new father();
        int gcd=a.f(26,11);
        System.out.println("最大公约数为："+gcd);
        a=new son();
        int f=a.f(26,11);
        System.out.println("最小公倍数为："+f);
    }


}
