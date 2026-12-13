import java.util.ArrayList;
import java.util.Iterator;
public class demo10 {
    static class Student{
        String name;

        public Student(String name) {
            this.name = name;
        }

        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> students=new ArrayList<>();
        students.add(new Student("张三"));
        students.add(new Student("李四"));
        students.add(new Student("王五"));

        Iterator<Student> it = students.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
        for (Student s : students){
            System.out.println(s);
        }

        students.removeIf(s -> "李四".equals(s.name));
        System.out.println(students);
    }
}
