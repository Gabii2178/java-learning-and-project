import java.util.ArrayList;
import java.util.List;

// ABSTRACTION: the general idea of employee
abstract class Employee {
    //ENCAPSULATION: private data + controlled access
    private final String id;
    private final String name;
    private double salary;

    Employee(String id, String name, double salary){
        this.id = id;
        this.name = name;
        setSalary(salary);
    }

    // getters to collect user information
    public String getId(){ return id; }
    public String getName(){ return name; }
    public double getSalary(){ return salary; }

    public void setSalary(double s){
        if(s < 0) throw new IllegalArgumentException("salary < 0");
        this.salary = s;
    }

    // every kind of employee calculates pay differently
    abstract double monthlyPay();
    abstract String role();

    @Override
    public String toString(){
        return String.format("%-6s %-10s %-10s %,10.0f FCFA",
        id, name, role(), monthlyPay());
    }
}

// INHERITANCE: each class below IS-A Employee
class FullTimeLecturer extends Employee {
    private double allowance;

    FullTimeLecturer(String id, String name, double salary, double allowance){
        super(id, name, salary);
        this.allowance = allowance;
    }

    @Override
    double  monthlyPay() { return getSalary() + allowance; }
    @Override
    String role() { return "Lecturer"; }
}

class PartTimeLecturer extends Employee {
    private int hours;
    private double ratePerHour;

    PartTimeLecturer(String id, String name, int hours, double rate){
        super(id, name, 0);
        this.hours = hours;
        this.ratePerHour = rate;
    }

    @Override
    double monthlyPay() { return hours * ratePerHour; }
    @Override
    String role() { return "Part-Time"; }
}

class Secretary extends Employee {
    Secretary(String id, String name, double salary) {
        super(id, name, salary);
    }
    @Override
    double monthlyPay() { return getSalary(); }
    @Override
    String role() { return "Secretary"; }
}
public class Main {
    public static void main(String[] args) {
        List<Employee> Staff = new ArrayList<>();
        Staff.add(new FullTimeLecturer ("E01", "Ngotte", 250000, 50000));
        Staff.add(new PartTimeLecturer("E02", "Fotso", 40, 5000));
        Staff.add(new Secretary("E03", "Mbah", 150000));

        double total = 0;
        // POLYMORPHISM: one loop, each object usesits own monthlyPay method
        for (Employee e : Staff) {
            System.out.println(e);
            total += e.monthlyPay();
        }
        System.out.printf("TOTAL PAYROLL: %,.0f FCFA%n", total);
    }
}