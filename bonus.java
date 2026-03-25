public class bonus {
    String name;
    private double salary;

    bonus(String name) {
        this.name = name;
    }

    void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }
    void claculateBonus() {
        double bonus=salary*0.10;
        System.out.println("Name "+ name);
        System.out.println("salary "+ salary);
        System.out.println("bonus "+bonus);
    }
    public static void main(String[] args) {
        bonus b1= new bonus("mayur");
        b1.setSalary(100000);
        b1.claculateBonus();
    }
}