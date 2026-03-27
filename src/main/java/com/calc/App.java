package com.calc;

public class App {
    public static void main(String[] args) {

        System.out.println("Simple Calculator using Maven");

        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(10,5));
        System.out.println("Subtraction: " + calc.sub(10,5));
        System.out.println("Multiplication: " + calc.mul(10,5));
        System.out.println("Division: " + calc.div(10,5));
    }
}