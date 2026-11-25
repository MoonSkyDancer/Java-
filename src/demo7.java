import com.sun.source.tree.TryTree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class demo7 {
    //继承
//    static class Person{
//        private String name;
//
//        {System.out.printf("Person实例化代码\n");};
//
//        public Person(String name) {
//            System.out.printf("Person构造方法\n");
//            this.name = name;
//        }
//
//        public void introduce(){
//            System.out.printf("我是"+ this.name +"\n");
//        }
//    }
//
//    static class Student extends Person{
//        private int age;
//        {System.out.printf("Student实例化代码\n");};
//
//        public Student(String name, int age) {
//            super(name);
//            System.out.printf("Student构造方法\n");
//            this.age = age;
//        }
//
//        @Override
//        public void introduce() {
//            super.introduce();
//            System.out.printf("我"+ this.age + "了\n");
//        }
//    }

//    public static void main(String[] args) {
//        Person p=new Person("张三");
//        p.introduce();
//        Student s=new Student("李四",18);
//        s.introduce();
//    }
    //多态
//    static class Animal{
//        private String name;
//
//        public Animal(String name) {
//            this.name = name;
//        }
//
//        public void sound(){
//            System.out.printf("吼叫\n");
//        }
//    }
//
//    static class Cat extends Animal{
//        public Cat(String name) {
//            super(name);
//        }
//
//        @Override
//        public void sound() {
//            super.sound();
//            System.out.printf("喵喵喵\n");
//        }
//        public void eat() {
//            System.out.printf("呀米呀米\n");
//        }
//    }
//
//    static class Dog extends Animal{
//        public Dog(String name) {
//            super(name);
//        }
//
//        @Override
//        public void sound() {
//            super.sound();
//            System.out.printf("汪汪汪\n");
//        }
//        public void drink() {
//            System.out.printf("叽咪叽咪\n");
//        }
//    }
//
//    public static void main(String[] args) {
//        Animal[] a={new Cat("mimi"),new Dog("wang wang")};
//        for (Animal an:a){
//            an.sound();
//            if(an instanceof Cat c)
//                c.eat();
//            else if (an instanceof Dog d) {
//                d.drink();
//            }
//        }
//    }
    //抽象类 接口
//    static abstract class Shape{
//        public abstract double area();
//    }
//    static interface Flyable{
//        public void fly();
//    }
//    static class Bird extends Shape implements Flyable{
//        @Override
//        public double area() {
//            return 0.9;
//        }
//
//        @Override
//        public void fly() {
//            System.out.printf("中国人能飞\n");
//        }
//    }
//    public static void main(String[] args){
//       Bird b=new Bird();
//
//       Shape s=b;
//       System.out.printf("输出"+ s.area()+"\n");
//
//       Flyable f=b;
//       f.fly();
//    }
    //匿名内部类
//    static interface Flyable{
//        public void fly();
//    }
//    static class Student{
//        private String name;
//        private int score;
//
//        public Student(String name, int score) {
//            this.name = name;
//            this.score = score;
//        }
//
//        @Override
//        public String toString() {
//            return "name='" + name + ", score=" + score;
//        }
//    }
//
//    public static void main(String[] args){
//        Flyable f=new Flyable() {
//            @Override
//            public void fly() {
//                System.out.printf("飞飞飞\n");
//            }
//        };;
//        f.fly();
//
//        Student stu[]={
//            new Student("张三",100),
//                new Student("李四",10),
//                new Student("王五",160),
//        };
//
//        Arrays.sort(stu, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.score-o2.score;
//            }
//        });
//
//        System.out.printf(Arrays.toString(stu));
//    }
    //异常
    static class SalaryException extends Exception{
        public SalaryException(String msg){
            super(msg);
        }
    }

    public static void main(String[] args){
        try {
            int a=10/0;
            int[] arr=new int[2];
            arr[5]=1;
        }catch (ArithmeticException e){
            System.out.printf("除0" + e.getMessage() + "\n");
        }finally {
            System.out.printf("finally\n");
        }

        try {
            int[] arr=new int[2];
            arr[5]=1;
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.printf("越界" + e.getMessage() + "\n");
        }finally {
            System.out.printf("finally\n");
        }

        try {
            setSalary(-100);
        } catch (SalaryException e) {
            System.out.println("工资异常：" + e.getMessage());
        }

        try{
            System.out.printf("return 测试\n");
            return;
        }finally{
            System.out.printf("finally在return之前执行\n");
        }
    }

    static void setSalary(double salary) throws SalaryException{
        if (salary<0)throw new SalaryException("工资不能为负数\n");
        System.out.printf("工资等于"+ salary+"\n");
    }
}
