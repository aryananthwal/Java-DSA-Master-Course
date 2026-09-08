class Solution {
    public boolean isPalindrome(String s) {
        // s = s.toLowerCase();
        // s = s.replaceAll("[^a-zA-Z0-9]", "");
        // int start = 0;
        // int end = s.length()-1;
        // boolean palindrome = true;
        // while(start < end){
        //     if(s.charAt(start) != s.charAt(end)){
        //         palindrome = false;
        //         break;
        //     }
        //     start++;
        //     end--;
        // }
        // return palindrome;

        if(s.isEmpty()){
            return true;
        } 
        int start = 0;
        int end = s.length()-1;
        while(start < end){
            if(!Character.isLetterOrDigit(s.charAt(start))){
                start++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(end))){
                end--;
            }
            else{
                if(Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end))){
                    return false;
                }
                start++;
                end--;
            }           
        }
        return true;
    }
}