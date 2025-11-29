package oopspkg;

class DefaultModifi {
    void defaultMethod() {
        System.out.println("Hiiiiiii");
    }
}

public class AccessModifierss {

    public static void main(String[] args) {
        DefaultModifi obj = new DefaultModifi(); 
        obj.defaultMethod();                     
    }
}
