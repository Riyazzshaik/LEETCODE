class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, Deque<Integer>> graph = new HashMap<>(n);
        Map<Integer, Integer> degree = new HashMap<>(n);

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        
        int[][] result = new int[n][2];
        int idx = n - 1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    result[idx][0] = stack.peek();
                    result[idx][1] = curr;
                    idx--;
                }
            }
        }

        return result;
    }
}