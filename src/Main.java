class Employee {
    private int id;
    private String name;
    private double baseSalary;

    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public int getId(){return id;}
    public String getName(){return name;}
    public double getBaseSalary(){return baseSalary;}
    public void setBaseSalary(double baseSalary){this.baseSalary = baseSalary;}
}

class Manager extends Employee {
    private double bonus;

    public Manager(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return (getBaseSalary() + (getBaseSalary() * bonus / 100));
    }

    public double getBonus() {return bonus;}
    public void setBonus(double bonus) {this.bonus = bonus;}
}

class Developer extends Employee {
    private double projectComplexity;

    public Developer(int id, String name, double baseSalary, double projectComplexity) {
        super(id, name, baseSalary);
        this.projectComplexity = projectComplexity;
    }

    @Override
    public double calculateSalary() {
        return (getBaseSalary() * projectComplexity);
    }

    public double getProjectComplexity() {return projectComplexity;}
    public void setProjectComplexity(double projectComplexity) {this.projectComplexity = projectComplexity;}

}

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager(1, "Ralf", 15000, 20);
        Developer developer = new Developer(2, "Anna", 20000, 2.5);
        System.out.println("Имя менеджера:" + manager.getName() + " Зарплата: " + manager.calculateSalary());
        System.out.println("Имя разработчика:" + developer.getName() + " Зарплата: " + developer.calculateSalary());
    }
}