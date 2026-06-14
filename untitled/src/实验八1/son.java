package 实验八1;

public class son extends father{
    public int f(int a, int b) {
        // 调用父类的f方法来获得最大公约数
        int gcd = super.f(a, b);
        // 最小公倍数 = (a * b) / 最大公约数
        return (a * b) / gcd;
    }
}
