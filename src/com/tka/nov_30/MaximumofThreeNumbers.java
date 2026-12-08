package com.tka.nov_30;

public class MaximumofThreeNumbers {
    public static void main(String[] args) {

        int a=10,b=20,c=30;

        if(a>b && a>c){
            System.out.println("Maximum: " + a);
        }
        else if(b>a && b>c){
            System.out.println("Maximum: " + b);
        }
        else{
            System.out.println("Maximum : " + c);
        }

}
}