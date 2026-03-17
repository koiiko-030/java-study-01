package com.itgongsi.hello;

import javax.swing.plaf.synth.SynthOptionPaneUI;

/**
 * Hello World 示例程序
 */
public class HelloWoerld {
    public static void main(String[] args) {
        System.out.println("helloworld");
        System.out.println("------------------");
        printHelloWorld();
        System.out.println("------------------");
        System.out.println(sum(1,2));

    }
    //打印3行HelloWorld
    public static void printHelloWorld(){
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
    }

    //求任意两个正数的和
    public static int sum(int a,int b){
        return a+b;
    }



}
























