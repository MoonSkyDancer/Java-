import java.util.HashSet;
import java.util.Objects;

public class demo13 {
    static class Student{
        String name;
        int age;

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public boolean equals(Object obj) {
            if(this==obj) return true;
            if (!(obj instanceof Student student)) return false;
            return age == student.age && Objects.equals(name, student.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }

        @Override
        public String toString() {
            return name + "." + age;
        }
    }

    public static void main(String[] args) {
        HashSet<Student> students =new HashSet<>();
        students.add(new Student("张三",19));
        students.add(new Student("李四",29));
        students.add(new Student("王五",39));

        System.out.println(students.size());

        for (Student student : students){
            System.out.println(student);
        }
    }
}
