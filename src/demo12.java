import java.util.ArrayList;

public class demo12 {
    static class Box<T>{
        private T value;

        public T get() {
            return value;
        }

        public void set(T value) {
            this.value = value;
        }
    }
    public static <T> void print(T value){
        System.out.println(value);
    }

    public static void main(String[] args) {
        Box<String> box=new Box<>();
        box.set("hello");
        System.out.println(box.get());

        print(100);
        print("java");

        ArrayList<Integer> numbers= new ArrayList<>();
        numbers.add(10);
        numbers.add(20);

        System.out.println(numbers);
    }
}
