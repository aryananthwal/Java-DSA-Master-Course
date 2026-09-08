class Solution {
    public void reverseString(char[] s) {
        // Best Case
        int start = 0;
        int end = s.length-1;
        while(start<end){
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }



        // This takes more Complexity.

        // String str = "";
        // for(int i=0;i<s.length;i++){
        //     str += s[i];
        // }
        // StringBuilder sb = new StringBuilder(str);
        // String rev = sb.reverse().toString();

        // for(int i=0;i<s.length;i++){
        //     s[i] = rev.charAt(i);
        // }

    }
}