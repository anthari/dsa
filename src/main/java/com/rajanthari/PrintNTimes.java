package com.rajanthari;

public class PrintNTimes {
    static void main() {
        printNTimes(10);
    }

    static void printNTimes(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}
