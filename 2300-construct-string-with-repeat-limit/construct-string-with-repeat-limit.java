class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        Map<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Freq> pq=new PriorityQueue<>((a,b)->
        b.key-a.key);
        for(char ele:hm.keySet())
        {
            pq.add(new Freq(ele,hm.get(ele)));
        }
        StringBuilder sb=new StringBuilder();
        ArrayList<Freq> list=new ArrayList<>();
        while(!pq.isEmpty())
        {
                Freq top=pq.poll();
                char ch=top.key;
                int cnt=top.value;
                int countToBeAdded=Math.min(repeatLimit,cnt);
                for(int i=0;i<countToBeAdded;i++)
                {
                    sb.append(ch);
                }
                if(cnt>repeatLimit){
                    if(pq.isEmpty())
                    {
                        break;
                    }
                    Freq top2=pq.poll();
                    char ch2=top2.key;
                    int cnt2=top2.value;
                    sb.append(ch2);
                    cnt2--;
                    if(cnt2>0)
                    {
                        pq.add(new Freq(ch2,cnt2));
                    }
                    pq.add(new Freq(ch,cnt-repeatLimit));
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

