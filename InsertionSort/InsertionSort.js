const InsertionSort=(nums)=>{
        for(let i=0;i<nums.length;i++){
            let j=i;
            while(j>0&&nums[j-1]>nums[j]){
                let temp=nums[j-1];
                nums[j-1]=nums[j];
                nums[j]=temp;
                j--;
            }

        }
        return nums;

}
const result = InsertionSort([2,4,15,67,5,9]);
console.log(result,"result");
