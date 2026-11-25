public class demo4 {

    public static class Student{
        private int uid;
        private String name;
        private int age;

        private static int count=0;

        static {
            System.out.print("static类已加载\n");
        }

        public Student(){
            count++;
        }

        public Student(int uid,String name,int age){
            this.uid=uid;
            this.name=name;
            this.Setage(age);
            count++;
        }

        public void Getuid(int uid){
            this.uid=uid;
        }

        public int Setuid(){
            return uid;
        }

        public void Getname(String name){
            this.name=name;
        }

        public String Setname(){
            return name;
        }

        public void Getage(int age){
            age=this.age;
        }

        public void Setage(int age){
            if (age>=0 && age<=120){
                this.age=age;
            }else{
                System.out.print("年龄校验错误\n");
            }
        }

        public void std(){
            System.out.println(uid + " " + name + " " + age);
        }

        public static int Getcount(){
            return count;
        }
    }

    public static class MathUtils{
        private MathUtils(){}

        public static int Max(int[] arr){
            int max=arr[0];
            for (int i=0;i<arr.length;i++){
                if(max<arr[i]){ max=arr[i]; }
            }
            return max;
        }

        public static int Min(int[] arr){
            int min=arr[0];
            for (int i=0;i<arr.length;i++){
                if(min>arr[i]){ min=arr[i]; }
            }
            return min;
        }

        public static double Avg(int[] arr){
            int sum=0;
            for(int i=0;i<arr.length;i++){
                sum+=arr[i];
            }
            return (double) sum/arr.length;
        }
    }

    public static void main(String[] args) {
        Student s=new Student(1,"张三",20);
        Student s1=new Student(2,"李四",200);
        s.std();
        s1.std();
        System.out.println(Student.Getcount());

        int[] arr={515,656,777,688,939};
        System.out.println(MathUtils.Max(arr) + " " + MathUtils.Min(arr) + " " + MathUtils.Avg(arr));
    }
}
