// Online Javascript Editor for free
// Write, Edit and Run your Javascript code using JS Online Compiler

// Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

// You must write an algorithm that runs in O(n) time.
var longestConsecutive = function(nums) {
  const set = new Set(nums);
   let longest = 0;
  console.log(set)

 
for (const num of set) {

        // Only start counting if num is the beginning of a sequence
        if (!set.has(num - 1)) {

            let currentNum = num;
            let currentLength = 1;

            while (set.has(currentNum + 1)) {
                currentNum++;
                currentLength++;
            }

            longest = Math.max(longest, currentLength);
        }
    }
    return longest;
  //  [100,4,200,1,3,2]
  
};

const result = longestConsecutive([100,4,200,1,3,2]);
console.log(result)