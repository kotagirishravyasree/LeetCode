class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Freq> pq=new PriorityQueue<>((a,b)->
         b.value-a.value);
        for(char ele:hm.keySet())
        {
            Freq f=new Freq(ele,hm.get(ele));
            pq.add(f);
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty())
        {
            Freq temp=pq.poll();
            int num=temp.value;
            char ch=temp.key;
            while(num!=0)
            {
                sb.append(ch);
                num--;
            }
        }
        return sb.toString();
        
    }
}
class Freq{
    char key;
    int value;
    Freq(char key,int value){
        this.key=key;
        this.value=value;
    }
}