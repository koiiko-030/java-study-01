package com.itgongsi.Variable;

public class VariableDemo1 {
    public static void main(String[] args) {
        //目标：认识变量
        printVariable();
    }
    //定义一个方法，来学习变量的定义
    public static void printVariable(){
        //定义变量：数据类型 变量名 = 初始值；
        int age = 18;
        System.out.println(age);

        //定义一个小数变量，存储一个学生的Java成绩；
        double score = 90.5;
        System.out.println(score);
        //sout+tab 可以快捷打出^^

        System.out.println("-----------");

        //为什么要用变量记录数据？

        int a = 10;
        int b = 20;
        //*要更改下列计算式里的数字
        /*不用一个个更改，只需要修改变量的数
         */
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a*1.0/b); // 使用浮点数除法避免结果总是 0
        System.out.println(a%b);
        System.out.println("-----------");
        System.out.println(a+b-a*b/a%b);
        System.out.println("-----------");

        //变量的特点，1.变量名必须唯一
        int age1 = 18;
        age1 = 20;
        System.out.println(age1);
        System.out.println("-----------");

        age1=age1 + 1;
        System.out.println(age1);

        System.out.println("-----------");
        //需求：微信钱包目前有9.9，发出去5元红包，收到6元红包，请实时输出钱包余额
        double money = 9.9;
        System.out.println(money);
        money = money - 5;
        System.out.println(money);
        money = money + 6;
        System.out.println(money);
        System.out.println("-----------");

        //一个字节B = 8bit，一个bit代表一个0或1，比如’6‘= ”00000110”占一个字节

        //存储的是二进制，所以+1
        char ch = 'A';//65的二进制
        System.out.println(ch + 1);//66

        System.out.println("-----------");

        //程序里可以直接写进制数据
        //0b表示二进制
        int i1 = 0b1010;
        System.out.println(i1);
        //0表示八进制
        int i2 = 010;
        System.out.println(i2);
        //0x表示十六进制
        int i3 = 0x10;
        System.out.println(i3);
        System.out.println("-----------");

        /*数据类型
        1.整数类型：
        byte 8bit=1字节，
        short 16bit=2字节，
        int 32bit=4字节（默认）
        long 64bit=8字节
        区别在于存储范围
         */
        byte j = 127;
        int i = 2147483647;
        //注意：定义随便一个整数，即使没超过long范围，但计算机里都默认是int类型所以会报错，在后面加上L或者l
        //long l1 = 2554522270;
        long l2 = 2554522270L;

        /*2.浮点类型：
        float 32bit=4字节，double 64bit=8字节（默认）
         */
        //注意：定义一个浮点数，计算机里都默认是double类型，所以会报错，想要保证是float类型，在后面加上f或者F
        //float f1 = 1.0;
        float f2 = 1.0f;
        double d = 1.0;

        /*3.字符类型：
        char 16bit=2字节
         */
        char c = 'a';

        /*4.布尔类型：
        boolean 1bit=1字节
         */
        boolean b1 = true;

        /*5.字符串类型：（不基本）
         String
         */
        //创建字符串对象，记住字符串数据
        String s = "hello world";

    }
}
