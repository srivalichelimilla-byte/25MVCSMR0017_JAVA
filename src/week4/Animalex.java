package week3;
class Tiger{
    void eat(){
        System.out.println("simple eating");

    }
    void eat(String chiken){
        System.out.println(chiken);

    }
    void eat(int bisleri){
        System.out.println(bisleri);
    }
}
public class Animalex {
    public static void main(String[] args) {
        Tiger obj=new Tiger();
        obj.eat();
        obj.eat("sneha chiken center");
        obj.eat(100);
    }

}
