package Basics;

public class ThrowsandThrowExample {static void validateAge(int age) throws IllegalArgumentException {
    if (age < 18)
        throw new IllegalArgumentException("Age must be 18 or above");
    else
        System.out.println("Valid age");
}

public static void main(String[] args) {
    try {
        validateAge(15);
    } catch (IllegalArgumentException e) {
        System.out.println("Caught exception: " + e.getMessage());
    }
}
}