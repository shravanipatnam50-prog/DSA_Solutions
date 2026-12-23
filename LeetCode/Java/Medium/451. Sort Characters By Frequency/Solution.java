class Solution {
    public String frequencySort(String s) 
    {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char ch:s.toCharArray()) 
        {
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Character> al=new ArrayList<>(hm.keySet());
        Collections.sort(al,(a,b)->hm.get(b)-hm.get(a));
        StringBuilder ans=new StringBuilder();
        for (int i = 0; i < al.size(); i++) {
            char ch = al.get(i);
            int frequency = hm.get(ch);
            for (int j = 0; j < frequency; j++) {
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}