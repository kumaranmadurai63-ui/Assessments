package corejavatest;

@FunctionalInterface
interface Greeting {

    void message();
}

public class Lambda {

    public static void main(String[] args) {

        Greeting greeting = () -> {
            System.out.println("Welcome to Java Programming");
        };

        greeting.message();
    }
}