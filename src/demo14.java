import java.util.HashMap;
import java.util.Map;

public class demo14 {
    static class Student{
        String name;

        public Student(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        HashMap<String,Student> students=new HashMap<>();
        students.put("1001",new Student("张三"));
        students.put("1002",new Student("李四"));
        students.put("1003",new Student("王五"));

        for (String id: students.keySet()){
            System.out.println(id + students.get(id));
        }

        for (Map.Entry<String,Student> entry : students.entrySet()){
            System.out.println(entry.getKey() + entry.getValue());
        }

        String text="helloword";
        HashMap<Character,Integer> counts=new HashMap<>();
        for (char c : text.toCharArray()){
            counts.put(c,counts.getOrDefault(c,0)+1);
        }

        System.out.println(counts);
    }
}
