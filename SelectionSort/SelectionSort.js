
var SelectionSort = function (nums){
    for(let i=0;i<nums.length-1;i++){
        // console.log(nums[i])
        let min=i;
        for(let j=i;j<nums.length;j++){
            if(nums[j]<nums[min]){
                min=j;
            }
        }
        let temp = nums[i];
        nums[i] = nums[min];
        nums[min] = temp;
    }  
    return nums;
}
const result= SelectionSort([2,4,15,67,5,9])

console.log(result)