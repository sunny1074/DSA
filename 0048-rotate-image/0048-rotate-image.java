class Solution {
    public void rotate(int[][] matrix) {
        Queue<Integer> qu = new LinkedList<>();

        int top1 = 0, left1 = 0;
        int right1 = matrix.length - 1;
        int bottom1 = matrix[0].length - 1;

        while (top1 <= bottom1 && left1 <= right1) {

            // Left → Right  (top row)
            for (int i = left1; i <= right1; i++)
                qu.add(matrix[top1][i]);
            top1++;

            // Top → Bottom (right column)
            for (int i = top1; i <= bottom1; i++)
                qu.add(matrix[i][right1]);
            right1--;

            // Right → Left (bottom row)
            if (top1 <= bottom1) {
                for (int i = right1; i >= left1; i--)
                    qu.add(matrix[bottom1][i]);
                bottom1--;
            }

            // Bottom → Top (left column)
            if (left1 <= right1) {
                for (int i = bottom1; i >= top1; i--)
                    qu.add(matrix[i][left1]);
                left1++;
            }
        }

        int top = 0;
        int left = 0;
        int right = matrix.length - 1;
        int bottom = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // Top to Bottom
            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = qu.poll();
            }
            right--;

            // Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    matrix[bottom][i] = qu.poll();
                }
                bottom--;
            }

            // Bottom to Top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    matrix[i][left] = qu.poll();
                }
                left++;
            }
            // Left to Right

            for (int i = left; i <= right; i++) {
                matrix[top][i] = qu.poll();
            }
            top++;
        }
    }
}