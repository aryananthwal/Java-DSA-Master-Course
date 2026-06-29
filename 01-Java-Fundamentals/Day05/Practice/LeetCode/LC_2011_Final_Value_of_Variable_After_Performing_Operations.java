class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int X = 0;
        for(int i=0;i<operations.length;i++){
            String op = operations[i];

            if(op.equals("++X") || op.equals("X++")){
                X += 1;
            }
            else{
                X -= 1;
            }
        }
        return X;
    }
}