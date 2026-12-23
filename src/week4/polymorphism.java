package week4;
class Mat {
    int add(int a, int b) {
        return a + b;

    }
    int add(int a, int b,int c) {
        return a + b + c;
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,30));

    }
}
/*
polymorphism - 2 types
compileTime polymorphism (method overloading)
RunTime polymorphism (method overriding)
------------------------------------------------
complieTIme polymorphism (method overloading)
--------------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
-------------------------------------------
RunTime polymorphism (method overriding)
-------------------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same


 */