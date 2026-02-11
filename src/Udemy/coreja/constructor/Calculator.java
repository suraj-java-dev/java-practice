package Udemy.coreja.constructor;

public class Calculator {

String name;
    Calculator(String empName){
        name = empName;

    }

    @Override
    public String toString() {
        return "Calculator{" +
                "name='" + name + '\'' +
                '}';
    }

}
