//6.综合设计：公司薪酬系统——Employee抽象类（抽象方法getSalary()），
// FullTimeEmployee（月薪/12）与PartTimeEmployee（时薪×小时）子类实现
// ，薪资为负时抛出自定义异常；
public class demo8 {
    static class SalaryException extends Exception{
        public SalaryException(String msg){super(msg);};
    }

    static abstract class Employee{
        protected String name;

        public Employee(String name) {
            this.name = name;
        }

        public abstract double getSalary() throws SalaryException;
    }
    static class FullTimeEmployee extends Employee{
        private double monthSalary;

        public FullTimeEmployee(String name, double monthSalary) {
            super(name);
            this.monthSalary = monthSalary;
        }

        @Override
        public double getSalary() throws SalaryException {
            double salary = monthSalary /12;
            if (salary<0)throw new SalaryException(name + "付费上班");
            return salary;
        }
    }
    static class PartTimeEmployee extends Employee{
        private double hourlyRate;
        private int hours;

        public PartTimeEmployee(String name, double hourlyRate, int hours) {
            super(name);
            this.hourlyRate = hourlyRate;
            this.hours = hours;
        }

        @Override
        public double getSalary() throws SalaryException {
            double salary=hourlyRate * hours;
            if(salary<0)throw new SalaryException(name + "一天白打工");
            return salary;
        }
    }
    public static void main(String[] args) {
        Employee[] emps = {
                new FullTimeEmployee("张三", 120000),
                new PartTimeEmployee("李四", 50, 100),
                new FullTimeEmployee("王五", -12000),
                new PartTimeEmployee("赵六", -10, 100)
        };

        for (Employee e : emps) {
            try {
                System.out.printf("%s 薪资：%.2f%n", e.name, e.getSalary());
            } catch (SalaryException ex) {
                System.out.println("异常：" + ex.getMessage());
            }
        }
    }
}
