class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        for (int row = 0; row < numRows; row++) {
            List<Integer> current = new ArrayList<>(Collections.nCopies(row + 1, 1));

            for (int col = 1; col < row; col++) {
                List<Integer> prev = triangle.get(row - 1);
                current.set(col, prev.get(col - 1) + prev.get(col));
            }

            triangle.add(current);
        }

        return triangle;
    }
}