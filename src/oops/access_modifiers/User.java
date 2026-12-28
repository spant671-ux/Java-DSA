package oops.access_modifiers;

public class User {
    String name = "Sans";
    private String password = "secret1234";

    void printPassword() {
        System.out.println(password);
    }

    public static void main(String[] args) {
        User user = new User();
        user.printPassword();
    }
}
