package TwoSum2;

class Solution{
      public int[] twoSum(int[] numbers, int target) {
        int l=0;
        int r = numbers.length-1;
        while(l<r){
            int find= target-numbers[l];
            if(find>numbers[r]){
                l++;

            }else if(find==numbers[r]){

                return new int[]{l+1,r+1};
            }

            else{
                r--;
            }
        }

        return new int[]{0, 0}; 
    }

}


public class TwoSum2 {
    
    public static void main(String[] args){
        Solution obj=new Solution();
        int [] result= obj.twoSum(new int []{2,3,4},6 );
        
        for(int r : result){
            System.out.println(r);
        }
    }
}


//[-1,0] -1 = output =[1,2]
// [2,3,4] 6 =[1,3]
//[2,3,4]= 6 = [1,3]
