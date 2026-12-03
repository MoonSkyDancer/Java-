import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class demo9 {
//    public class ConcatPerf{
//        static final int N=100_000;
//        static final String PIECE="a";
//
//        static long testString(){
//            long start=System.nanoTime();
//            String s="";
//            for (int i = 0; i <N; i++) {
//                s+=PIECE;
//            }
//            long end=System.nanoTime();
//            return end-start;
//        }
//
//        static long testStringBuilder(){
//            long start=System.nanoTime();
//            StringBuilder sb=new StringBuilder();
//            for (int i = 0; i <N; i++) {
//                sb.append(PIECE);
//            }
//            long end=System.nanoTime();
//            return end-start;
//        }
//    }
    public static void main(String[] args) {
//        Scanner scanner=new Scanner(System.in);
//        System.out.print("请输入一串字符串");
//        String context=scanner.nextLine();
//        scanner.close();
//
//        String reverseByChatAt="";
//        for (int i = context.length()-1; i >=0 ; i--) {
//            reverseByChatAt+=context.charAt(i);
//        }
//        System.out.print("逆转:" + reverseByChatAt);
//
//        String reverseByBuilder=new StringBuilder(context).reverse().toString();
//        System.out.print("转逆:" + reverseByBuilder);
//
//        int upper=0;
//        int lower=0;
//        int digit=0;
//        for (int i = 0; i < context.length() ; i++) {
//            char ch=context.charAt(i);
//            if (ch>='A' && ch<='Z'){
//                upper++;
//            } else if (ch>='a' && ch<='z') {
//                lower++;
//            } else if (ch>='0' && ch<='9') {
//                digit++;
//            }
//            else {
//                break;
//            }
//        }
//
//        System.out.printf("大写:"+upper);
//        System.out.printf("小写:"+lower);
//        System.out.printf("数字:"+digit);
//        String phonenumer="13811115678";
//        StringBuilder s=new StringBuilder(phonenumer);
//        s.replace(3,7,"****");
//        System.out.printf("替换后:" + s);

//        System.out.printf("循环次数" + ConcatPerf.N + "拼接片段=" + ConcatPerf.PIECE + "\n");
//        System.out.printf("=========================================\n");
//
//        ConcatPerf.testStringBuilder();
//        long minStr=Long.MAX_VALUE;
//        for (int i = 1; i <= 2; i++) {
//            long ns=ConcatPerf.testString();
//            System.out.printf("String 第%d轮:%.2f ms%n",i,ns/1_000_000.0);
//            minStr=Math.min(minStr,ns);
//        }
//
//        long minSb=Long.MAX_VALUE;
//        for (int i = 1; i <= 3; i++) {
//            long ns=ConcatPerf.testStringBuilder();
//            System.out.printf("StringBuilder 第%d轮:%.2f ms%n",i,ns/1_000_000.0);
//            minSb=Math.min(minSb,ns);
//        }
//
//        System.out.println("========================================");
//        System.out.printf("String         最优: %.2f ms%n", minStr / 1_000_000.0);
//        System.out.printf("StringBuilder  最优: %.2f ms%n", minSb / 1_000_000.0);
//        if (minSb > 0) {
//            System.out.printf("String 比 StringBuilder 慢约 %.1f 倍%n", (double) minStr / minSb);
//        }

//        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy年MM月dd日");
//        LocalDate now=LocalDate.now();
//        String nowFormatter=formatter.format(now);
//        System.out.printf(nowFormatter + "\n");
//
//        System.out.printf("请输入出生日期:");
//        Scanner sc=new Scanner(System.in);
//        String birthday=sc.nextLine().trim();
//        DateTimeFormatter birthdayFmt=DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        LocalDate birth;
//        birth=LocalDate.parse(birthday,birthdayFmt);
//
//        long days= ChronoUnit.DAYS.between(birth,now);
//        System.out.println("从出生到今天一共存活了 " + days + " 天。");

//        Random rnd=new Random();
//        StringBuilder sb=new StringBuilder();
//        for (int i = 0; i < 4; i++) {
//            int type= rnd.nextInt(3);
//            char c = ' ';
//            if (type==0){
//                c=(char)('A'+ rnd.nextInt(26));
//            } else if (type==1) {
//                c=(char)('a'+rnd.nextInt(26));
//            } else if (type==2) {
//                c=(char)('0'+ rnd.nextInt(10));
//            }
//            sb.append(c);
//        }
//        System.out.printf(sb.toString());

        String phone="1[3-9]\\d{9}";
        String email="[a-zA-Z0-9._]+@[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)+";
        String phoneex="(?<!\\d)1[3-9]\\d{9}(?!\\d)";

        String[] phones = {"13812345678", "15900001111", "12345678901", "1381234567", "03812345678", "138123456789"};
        for (String p:phones){
            System.out.printf(p + "->" + (p.matches(phoneex) ? "true" : "false" + "\n"));
        }

        String[] emails = {"abc@163.com", "hello.world@gmail.com", "a_b@qq.cn", "abc@.com", "@163.com", "abc@163", "abc@163..com"};
        for (String e:emails){
            System.out.printf(e + "->" + (e.matches(email) ? "true" : "false") + "\n");
        }

        String text = "Zhang 13812345678, Li 15900001111, bad-12digit 192102310178, Wang 18899998888.";
        Pattern pattern=Pattern.compile(phoneex);
        Matcher matcher=pattern.matcher(text);
        int count=0;
        while (matcher.find()){
            count++;
            System.out.printf("[" + count + "]" + matcher.group() + "@index" + matcher.start() + "\n");
        }
        System.out.printf("total: " + count);
    }
}
