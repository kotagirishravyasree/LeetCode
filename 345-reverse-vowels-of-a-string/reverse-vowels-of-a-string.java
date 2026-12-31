class Solution {
    public String reverseVowels(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        StringBuilder sb=new StringBuilder();
        List<Character> list=new ArrayList<>();
        for(int i=0;i<rev.length();i++)
        {
            char ch=rev.charAt(i);
            if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'
            ||ch=='u'||ch=='U')
            {
                list.add(ch);
            }
        }
        int index=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'
            ||ch=='u'||ch=='U')
            {
                sb.append(list.get(index++));
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}