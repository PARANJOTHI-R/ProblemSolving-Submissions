class Solution {
    public boolean canFinish(int n, int[][] arr) {
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < n; i++)
            list.add(new ArrayList<>());
        Queue<Integer> q = new LinkedList<>();
        int[] indegree = new int[n];
        for (int[] inside : arr) {
            int course = inside[0];
            int prereq = inside[1];
            indegree[course]++; //prereq muducha tha course panna mudiyum do prereq->course  so course indegree is incresed
            list.get(prereq).add(course); // we need this inorder to reduce the indegree of the course as when we process the prereq eventually it is removed and indegree need to be reduced
        }
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }
        int count = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            count++;
            for (int i = 0; i < list.get(node).size(); i++) {
                int next = list.get(node).get(i);
                indegree[next]--;
                if (indegree[next] == 0)
                    q.offer(next);
            }
        }
        return count == n;
    }
}