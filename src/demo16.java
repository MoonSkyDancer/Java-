import java.awt.print.Book;
import java.util.HashMap;
import java.util.Map;

public class demo16 {
    static class Reservation{
        String user;
        String time;

        public Reservation(String user, String time) {
            this.user = user;
            this.time = time;
        }

        @Override
        public String toString() {
            return "预订人" + user + "使用时间" + time;
        }

        static Map<String,Reservation> reservations=new HashMap<>();

        static void book(String roomNo, String user, String time) {
            if (reservations.containsKey(roomNo)) {
                System.out.println("预订失败：" + roomNo + " 已被预订");
                return;
            }

            reservations.put(roomNo, new Reservation(user, time));
            System.out.println("预订成功：" + roomNo);
        }

        static void query(String roomNo){
            Reservation reservation =reservations.get(roomNo);

            if (reservation==null){
                System.out.println(roomNo+ "没了");
            }else{
                System.out.println(roomNo+ "->" + reservation);
            }
        }

        static void cancel(String roomNo){
            Reservation removed =reservations.remove(roomNo);

            if (removed==null){
                System.out.println("取消失败" + roomNo);
            }else{
                System.out.println("已取消" + roomNo);
            }
        }

        static void statistic(){
            System.out.println(reservations.size());

            for (Map.Entry<String,Reservation> entry : reservations.entrySet()){
                System.out.println(entry.getKey() + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Reservation.book("A101","张三","09:00-10:00");
        Reservation.book("A102","李四","14:00-15:00");
        Reservation.book("A103","王五","10:00-11:00");

        Reservation.query("A101");

        System.out.println("当前预订:");
        Reservation.statistic();

        Reservation.cancel("A101");

        System.out.println("取消后的预定:");
        Reservation.statistic();
    }
}
