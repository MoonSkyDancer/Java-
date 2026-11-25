import java.util.Scanner;

public class demo5 {
    public static void main(String[] args) {
        //回文数
        System.out.print("请输入一个数字:");
        Scanner scanner=new Scanner(System.in);
        int x=scanner.nextInt();
        if(x<0){
            System.out.println("不是回文数");
        }
        int star=0;
        int y=0;
        int end=x;
        while(end!=0){
            star=end%10;
            y=y*10+star;
            end=end/10;
        }
        System.out.println(x==y?"是回文数":"不是回文数");
    }
}
