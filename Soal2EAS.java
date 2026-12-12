// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Soal2EAS {
    public static void main(String[] args) {

        // Soal 2 a
        String pesan_aku = "aku jago";
        int sebanyak_n_kali = 10;
        
        soal2a(pesan_aku, sebanyak_n_kali);

        // Soal  b

        int ipk = 1;

        System.out.println(soal2b(ipk));
    }

    public static void soal2a(String pesan, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(pesan);
        }
    }

    public static boolean soal2b(int bil) {
        if (bil % 2 == 0) return true;
        else return false;
    }
}