import java.util.LinkedList;

public class demo11 {
    public static void main(String[] args) {
        LinkedList<Integer> queue= new LinkedList<>();
        queue.addLast(10);
        queue.addLast(20);
        queue.addLast(30);

        while (!queue.isEmpty()){
            System.out.println(queue.removeFirst());
        }

        System.out.println(queue);
    }
}
