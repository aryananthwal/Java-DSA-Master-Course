class Solution {
    public String reverseWords(String s) {
        String arr[] = s.split(" ");
        for(int i=0;i<arr.length;i++){
            arr[i] = reverse(arr[i]);
        }
        return String.join(" ", arr);
    }
    private String reverse(String a){
        int start = 0;
        int end = a.length()-1;
        char[] characters = a.toCharArray();
        while(start < end){
            char temp = characters[start];
            characters[start] = characters[end];
            characters[end] = temp;
            start++;
            end--;
        }
        return new String(characters);
    }
}