package 实验八1;

public class father {

    public int f(int a,int b){
        if(a<b){
            int temp=0;
            b=temp;
            b=a;
            a=temp;

        }
        while(b > 0){ // 求最大公约数
            if(a == b){
                return a;
            }else{
                int temp = a%b;
                a = b;
                b = temp;
            }
        }

        return a;
    }



}

