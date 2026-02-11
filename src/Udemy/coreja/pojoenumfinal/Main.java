package Udemy.coreja.pojoenumfinal;

public class Main {
    public static void main(String[] args) {
       // EnumSample[] values = EnumSample.values();

        /* Common method which is used
        values()
        ordinal
        valueOf
        name
         */
        for(EnumSample sample : EnumSample.values()){
            System.out.println(sample.ordinal());
        }

        EnumSample enumVAriable = EnumSample.valueOf("FRIDAY");
        System.out.println(enumVAriable.name());
    }
}
