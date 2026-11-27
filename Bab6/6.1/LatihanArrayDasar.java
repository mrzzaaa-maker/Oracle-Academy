public class LatihanArrayDasar {
    public static void main(String[] args) {
        int[] score = new int[9];
        float[][] price = new float[10][3];

        long[][] matrix = {
            {5L, 5L, 5L},
            {5L, 5L, 5L},
            {5L, 5L, 5L},
            {5L, 5L, 5L}
        };

        byte[] values = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

        System.out.print("Output No. 3: ");
        int num[] = {7, 7, 6, 6, 5, 5, 4, 4};
        for (int i = 0; i < 8; i = i + 2) {
            System.out.print(num[i]);
        }
        System.out.println();

        System.out.println("Output No. 4:");
        int[][] num2D = {{3, 3, 3}, {2, 2, 2}};
        int[] array = {4, 3, 2};
        for (int i = 0; i < 3; i++) {
            num2D[1][i] = num2D[0][i] + array[i];
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(num2D[i][j]);
            }
            System.out.println();
        }
    }
}
