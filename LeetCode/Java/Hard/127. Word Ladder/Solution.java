class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        if(!set.contains(endWord)) 
        {
            return 0;
        }
        Queue<String> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        q.add(beginWord);
        visited.add(beginWord);
        int count = 1;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                String curr = q.poll();
                if(curr.equals(endWord)) {
                    return count;
                }
                char[] arr = curr.toCharArray();
                for(int j = 0; j < arr.length; j++) {
                    char original = arr[j];
                    for(char ch = 'a'; ch <= 'z'; ch++) {
                        arr[j] = ch;
                        String nextWord = new String(arr);
                        if(set.contains(nextWord) && !visited.contains(nextWord)) {
                            visited.add(nextWord);
                            q.add(nextWord);
                        }
                    }
                    arr[j] = original;
                }
            }
            count++;
        }
        return 0;
    }
}
