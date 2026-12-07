class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();

        for(int student : students) {
            q.offer(student);
        }
        
        int i = 0;
        int rotations = 0;

        while(!q.isEmpty() && i < sandwiches.length) {
            
            if(q.peek() == sandwiches[i]) {
                q.remove();
                i++;
                rotations = 0;

            } else {
                q.add(q.remove());
                rotations++;

                if(rotations == q.size()) {
                    return q.size();
                }
            }

        }
        return q.size();

        
        
    }
}