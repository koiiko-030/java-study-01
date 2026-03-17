package com.itgongsi.literal;

public class literaldemo {

    public static void main(String[] args) {
        literaldemo demo = new literaldemo();
        demo.printLiteral();
    }

    /**
     * 打印各种类型的字面量和特殊字符
     */
    public void printLiteral() {
        //帮我直接输出常见的字面量
        //1.布尔值（真或者假）
        System.out.println(true);
        System.out.println(false);
        //2.数值（整型）直接写
        System.out.println(100);
        //3.长整型
        System.out.println(100L);
        //4.浮点数（小数）
        System.out.println(100.0);
        //5.字符（只有一个字符）用单引号
        System.out.println('a');
        //6.字符串（多个字符）用双引号
        System.out.println("hello world");
        //7.null（空值）- 直接输出字符串"null"
        System.out.println("null");

        //掌握一些特殊的字符，比如换行符\n、换页符\f
        System.out.println("hello\nworld");
        System.out.println("hello\fworld");

    }

}

