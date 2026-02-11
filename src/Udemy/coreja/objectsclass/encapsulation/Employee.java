package Udemy.coreja.objectsclass.encapsulation;

public class Employee {
    private int empId;
    private String empName;

    public void setEmpId(int empId) {
        this.empId = empId;
    }
    public void setEmpName(String empName){
        this.empName = empName;
    }
    public String getEmpName(){
        return empName;
    }
    public int getEmpId(){
        return empId;
    }
}
