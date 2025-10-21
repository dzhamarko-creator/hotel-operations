
public class Employee {
    String id;
    String name;
    String department;
    double payRate;
    double hours;

    public Employee(String empId, String empName, String dept, double rate, double hrs) {
        id = empId;
        name = empName;
        department = dept;
        payRate = rate;
        hours = hrs;
    }

    public double getRegularHours() {
        if (hours > 40) return 40;
        else return hours;
    }

    public double getOvertimeHours() {
        if (hours > 40) return hours - 40;
        else return 0;
    }

    public double getTotalPay() {
        return (getRegularHours() * payRate) + (getOvertimeHours() * payRate * 1.5);
    }
}