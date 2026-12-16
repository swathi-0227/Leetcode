class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(isVowel(ch)){
                count++;
            }
        }
        int maxi=count;
        for(int i=k;i<s.length();i++){
            char ch=s.charAt(i);
            if(isVowel(ch)){
                count++;
            }
            if(isVowel(s.charAt(i-k))){
                count--;
            }
            maxi=Math.max(maxi,count);
        }
        return maxi;
    }
    private boolean isVowel(char ch){
        return ch=='a'|| ch=='e'|| ch=='i' || ch=='o' || ch=='u';
    }
}