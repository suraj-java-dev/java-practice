package Udemy.coreja.defaultstatic.demo;

public interface Teacher {
    default boolean isCorrect(){
        return true;
    }
}
