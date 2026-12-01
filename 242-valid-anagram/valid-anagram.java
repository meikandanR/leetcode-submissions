class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char []ch1=s.toCharArray();
        char[]ch2=t.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        for(int i=0;i< ch1.length;i++){
            // for(int j=i;j<i+1;j++){
                if(ch1[i]!=ch2[i]){
                    return false;
                }
            // }
        }
        return true;
    }
}