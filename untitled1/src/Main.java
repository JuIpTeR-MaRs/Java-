//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
import java.util.Scanner;
class First{

    public void aMethod(){
        System.out.println("11111");
    }
    public First(){
        aMethod();
    }
}

class Second extends First{
    public void aMethod(){
        System.out.println("5555555");
    }
}
public class Main {
    public static void main(String[] args) {
   new Second();

    }
}