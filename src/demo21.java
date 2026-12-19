import java.io.*;

public class demo21 {
    public static void main(String[] args) throws Exception {
        Student s=new Student("张三",20);

        try (ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("student.txt"))){
            oos.writeObject(s);
        }

        try (ObjectInputStream ois=new ObjectInputStream(new FileInputStream("student.txt"))){
            Student stu=(Student) ois.readObject();
            System.out.println(stu);
        }
    }
    static class Student implements Serializable{
        private static final long serialVersionUID=1L;
        private String name;
        private int age;

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Student{name=" + name + ",age=" + age+"}";
        }
    }
}
