package com.practice.arrayprogram;
// ye code se last duplicate milega means 2 duplicate rahte he input me to
// aur mere sbhi duplicate chahiye to dusre class me code he
public class DuplicateElement {
    public static void main(String[] args) {
        int[] a = {3, 1, 4, 1, 5};

        // output :: 1
        int temp = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {

                if (a[i] == a[j]) {
                    temp = a[i];
                }
            }

        }
        System.out.println(temp);
    }

}
