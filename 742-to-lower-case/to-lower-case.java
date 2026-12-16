class Solution {
    public String toLowerCase(String s) {
        char[] ch=s.toCharArray();


        for(int i=0;i<s.length();i++)
        {
            ch[i]=Character.toLowerCase(ch[i]);
        }
        
        System.out.println(ch.toString());

        return new String(ch);
    }
}