class Solution {
    public long appealSum(String s) {
        int[] last=new int[26];
        Arrays.fill(last,-1);
        long ans=0;
        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i) - 'a';
            ans += (long)(i-last[ch]) *(s.length()-i);
            last[ch] = i;
        }
        return ans;
    }
}