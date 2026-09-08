class Solution {
    public int mostWordsFound(String[] sentences) {
        int n = sentences.length;
        int maxLen = 0;
        for(int i=0;i<n;i++){
            int currLen = 1;     // Because if there are 2 whitspaces, then there are 3 words
            for(int j=0;j<sentences[i].length();j++){
                if(sentences[i].charAt(j) == ' '){
                    currLen++;
                }
            }
            maxLen = Math.max(currLen, maxLen);
        }
        return maxLen;
    }
}