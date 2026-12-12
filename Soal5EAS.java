// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class Soal5EAS {
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int baris_i = 0;
        int baris_j = 2;

        int[] barisPertama = matrix[baris_i];
        int[] barisKedua = matrix[baris_j];

        matrix[baris_i] = matrix[baris_j];
        matrix[baris_j] = matrix[baris_i];

         for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }
}