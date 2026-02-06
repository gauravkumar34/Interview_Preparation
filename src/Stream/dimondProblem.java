package Stream;

interface A{
    default void show(){
        System.out.println("Aplha");
    }
}
interface B extends A{
    default void show(){
        System.out.println("Beta");
    }
}

interface C extends A{
    default void show(){
        System.out.println("Gama");
    }
}
public class dimondProblem implements B,C {
    @Override
    public void show(){
        B.super.show();
        System.out.println("Demo");
    }
    public static void main(String[] args) {
        new dimondProblem().show();

    }
}
