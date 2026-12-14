package com.example.Devopscie2;

//public class Calculator {
//
//    public int add(int a, int b) {
//        return a + b;
//    }
//
//    public int subtract(int a, int b) {
//        return a - b;
//    }
//
//    public int multiply(int a, int b) {
//        return a * b;
//    }
//
//    public double divide(int a, int b) {
//        if (b == 0) {
//            throw new ArithmeticException("Cannot divide by zero");
//        }
//        return (double) a / b;
//    }

//public class Calculator {
//
//    // Code Smell: Unused variable
//    private int unusedValue = 100;
//
//    // Code Smell: Duplicate logic and unnecessary variable
//    public int add(int a, int b) {
//        int result = a + b;
//        System.out.println("Addition performed");
//        return result;
//    }
//
//    // Code Smell: Unnecessary variable
//    public int subtract(int a, int b) {
//        int result = a - b;
//        return result;
//    }
//
//    // Code Smell: Poor naming and unnecessary condition
//    public int multiply(int a, int b) {
//        int x = a * b;
//
//        if (x >= 0) {
//            return x;
//        } else {
//            return x;
//        }
//    }
//
//    // Bug: Incorrect division logic
//    public double divide(double a, double b) {
//        return a * b;
//    }
//
//    // Code Smell: Magic number
//    public boolean isPositive(int number) {
//        if (number > 0) {
//            return true;
//        }
//        return false;
//    }

public class Calculator {

    // Intentional issue: unused private field
    private int unusedValue = 100;

    // Intentional issue: unnecessary local variable
    public int add(int a, int b) {
        int result = a + b;
        System.out.println("Addition performed");
        return result;
    }

    // Intentional issue: unnecessary local variable
    public int subtract(int a, int b) {
        int result = a - b;
        return result;
    }

    // Intentional issue: redundant conditional
    public int multiply(int a, int b) {
        int x = a * b;

        if (x >= 0) {
            return x;
        } else {
            return x;
        }
    }

    // Correct division logic
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    // Intentional issue: redundant if-else
    public boolean isPositive(int number) {
        if (number > 0) {
            return true;
        } else {
            return false;
        }
    }
}


