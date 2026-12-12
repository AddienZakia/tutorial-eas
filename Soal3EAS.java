// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Soal3EAS {
    public static void main(String[] args) {
        int[][] m = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        
        int totalnya = banyakElementGenap(m);

        System.out.println("Jumlah anu: " + totalnya);
    }

    public static boolean isgenap(int bil) {
        if (bil % 2 == 0) return true;
        else return false;
    }

    public static int banyakElementGenap(int[][] myMatriks) {
        int total = 0;
        
        for (int i = 0; i < myMatriks.length; i++) {
            for (int j = 0; j < myMatriks[i].length; j++) {
                if (isgenap(myMatriks[i][j]) == true) total += 1;
                
            }
        }

        return total;
    }
    
}