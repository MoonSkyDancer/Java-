import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class demo22 {
    static final String FILE = "votes.dat";
    static Map<String,Integer> votes=new HashMap<>();

    public static void main(String[] args) {
        load();
        Scanner sc= new Scanner(System.in);
        while (true){
            System.out.println("\n1.投票 2.查看票数 3.重置 4.退出");
            System.out.println("请选择:");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    vote(sc);
                    break;
                case 2:
                    show();
                    break;
                case 3:
                    reset();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("输入错误");
            }
        }
    }

    static void vote(Scanner sc){
        System.out.println("候选人:" + votes.keySet());
        System.out.println("请输入候选人名字:");
        String name=sc.next();
        if (!votes.containsKey(name)){
            System.out.println("没有这个人");
            return;
        }
        votes.put(name,votes.get(name)+1);
        save();
        System.out.println("投票成功" + name + "当前" + votes.get(name) + "票");
    }

    static void show(){
        for (Map.Entry<String,Integer> e : votes.entrySet()){
            System.out.println(e.getKey() + ":" + e.getValue() + "票");
        }
    }

    static void reset(){
        for (String name : votes.keySet()){
            votes.put(name,0);
        }
        save();
        System.out.println("已重置");
    }

    static void load(){
        File f=new File(FILE);
        if(f.exists()){
            try (ObjectInputStream ois =new ObjectInputStream(new FileInputStream(f))){
                votes=(Map<String, Integer>) ois.readObject();
                return;
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        votes.put("张三",0);
        votes.put("李四", 0);
        votes.put("王五", 0);
        save();
    }

    static void save(){
        try (ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(FILE))){
            oos.writeObject(votes);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

}
