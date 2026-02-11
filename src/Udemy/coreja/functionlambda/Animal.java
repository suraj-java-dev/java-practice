package Udemy.coreja.functionlambda;

@FunctionalInterface
public interface Animal {
    void showDisplay();

    default boolean isDisplay(){
        return true;
    }
    static int toSum(){
        return 110;
    }
  //  void multiply();
}
