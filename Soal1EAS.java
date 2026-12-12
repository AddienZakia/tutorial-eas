// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Soal1EAS {
    public static void main(String[] args) {
        int number = 4;
        int[] set = new int[1];
        set[0] = 10;

        System.out.println("1. Angka: " + number + " dan himmpunan[0]: " + set[0]);

        myMethod(number, set);
        System.out.println("1. Angka: " + number + " dan himmpunan[0]: " + set[0]);
    }

    public static void myMethod(int A, int[] B) {
        A = 5;
        B[0] = A+3;
    }
}