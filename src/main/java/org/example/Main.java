package org.example;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.

class Calculator{
    int a;
    public  int add(int n1, int n2){
        int r = n1+n2;
        System.out.println(r);
        return r;

    }
    public  int add(int n1, int n2,int n3){
        int r = n1+n2+n3;
        System.out.println(r);
        return r;

    }
    public  int add(int n1, int n2, int n3, int n4){
        int r = n1+n2+n3+n4;
        System.out.println(r);
        return r;

    }

}
public class Main {
    public static void main(String[] args) {
        int num1 = 2;
        int num2 = 3;
        int nun3 = 5;
        Calculator calculator = new Calculator();
        calculator.add(num1,num2,nun3);


    }
}