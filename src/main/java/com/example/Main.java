package com.example;

public class Main {
    public static void main(String[] args) {
        calculator Calculator=new calculator();
        System.out.println("JAVA CALCULATOR");
        System.out.println("Addition: "+Calculator.add(10,5));
        System.out.println("Subtraction: "+Calculator.subtract(10,5));
        System.out.println("Multiplication: "+Calculator.multiply(10,5));
        System.out.println("Division: "+Calculator.divide(3, 5));
        System.out.println("Modulus: "+Calculator.modulus(10,3));


    }
}