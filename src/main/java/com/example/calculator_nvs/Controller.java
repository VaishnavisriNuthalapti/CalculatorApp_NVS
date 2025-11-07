package com.example.calculator_nvs;

public class Controller {
    private double num1;
    private double num2;
    private String operator;
    void setNum1(double num1) {

        this.num1=num1;
    }
    void setNum2(double num2){
        this.num2=num2;
    }
    void setOperator(String op){

        this.operator=op;
    }

    public double calculate() {
        switch (operator){
            case "+":
                return num1+num2;

            case "-":
                return num1-num2;

            case "*":
                return num1*num2;

            case "/":
                return num1/num2;

            default:
                return 0;

        }
    }

}
