package week5;

class SrivalliDad {
    void laddu() {
        System.out.println("SrivalliDad won");
    }

}

class Srivalli extends SrivalliDad {
    void laddu() {
        System.out.println("Srivalli won");
    }

    void jumka() {
        System.out.println("gold jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
        SrivalliDad obj1 = new SrivalliDad();
        Srivalli obj2 = new Srivalli();

        SrivalliDad obj = new Srivalli();
        obj.laddu();
        obj2.jumka();

    }
}
/*
SrivalliDad obj=new Pravalika();
reference            actual object
 */