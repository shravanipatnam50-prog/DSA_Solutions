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
        for(Character ch:al) 
        {
            int freq=hm.get(ch);
            for(int i=0;i<freq;i++) 
            {
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}
