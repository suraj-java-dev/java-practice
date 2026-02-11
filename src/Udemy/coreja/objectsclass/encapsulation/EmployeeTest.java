package Udemy.coreja.objectsclass.encapsulation;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setEmpId(2);
        emp.setEmpName("suraj");
        System.out.println(emp.getEmpId());
        System.out.println(emp.getEmpName());
    }
}
