// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Soal4EAS {
    public static void main(String[] args) {
        int n1 = 0;
        int n2 = -5;

        if (n1 > 0) {
            System.out.println("Luaran = " + jawab2(n1, n2));
        } else {
            System.out.println("Luaran = " + (-1 * jawab3(n1, n2)));
        }
    }

    public static int jawab2(int n1, int n2) {
        if (n1 == 0) return 0;
        else if (n1 == 1) return n2;
        else return (n2 + jawab2(n1 - 1, n2));
    }

    public static int jawab3(int n1, int n2) {
        if (n1 == 0) return 0;
        else return (n2 + jawab3(n1 + 1, n2));
    }
}