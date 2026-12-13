import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class demo15 {
    static class Student{
        String name;
        int score;

        public Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        List<Student> students= Arrays.asList(
                new Student("张三",90),
                new Student("李四",91),
                new Student("王五",92),
                new Student("赵六",93)
        );

        List<String> names=students.stream()
                .filter(s->s.score>=80)
                .map(s->s.name)
                .collect(Collectors.toList());
        System.out.println(names);
    }
}
