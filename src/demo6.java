public class demo6 {
    static class animmal{
        private int age;
        private String color;

        public animmal() {
        }

        public animmal(int age, String color) {
            this.age = age;
            this.color = color;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public void eat(String something){
            System.out.printf("吃"+something);
        }
    }

    static class dog extends animmal{
        public dog() {
        }

        public dog(int age, String color) {
            super(age, color);
        }

        @Override
        public void eat(String something) {
            System.out.printf( getAge() + "的" + getColor() + "狗" + "在吃" +something );
        }

        public void lookhouse(){
            System.out.printf("看家");
        }
    }

    static class cat extends animmal{
        public cat() {
        }

        public cat(int age, String color) {
            super(age, color);
        }

        @Override
        public void eat(String something) {
            System.out.printf( getAge() + "的" + getColor() + "猫" + "在吃" +something );
        }

        public void catchmouse(){
            System.out.printf("抓老鼠");
        }
    }

    public static class person{
        private String name;
        private int age;

        public person() {
        }

        public person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void keeppet(animmal a,String something){
            if(a instanceof dog d){
                System.out.println("年龄为" + age + "岁的" + name + "养了一只" + a.getColor() + "颜色的" + a.getAge() + "岁的狗");
                d.eat(something);
            } else if (a instanceof  cat c) {
                System.out.println("年龄为" + age + "岁的" + name + "养了一只" + c.getColor() + "颜色的" + c.getAge() + "岁的猫");
                c.eat(something);
            }else{
                System.out.printf("无");
            }
        }
    }
    
    public static void main(String[] args) {
        person p=new person("张三",20);
        dog d=new dog(2,"黑");
        cat c=new cat(3,"红");
        p.keeppet(d,"骨头");
        p.keeppet(c,"小鱼干");
    }
}
