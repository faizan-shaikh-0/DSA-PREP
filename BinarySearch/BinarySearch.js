const binarySerch=(arr, target)=>{
let low=0,high=arr.length;


while(low<high){
let mid= low + Math.floor((high - low) / 2)
    if(target>arr[mid]){
        low=mid+1;
        
    } else if(arr[mid]===target){
        return arr[mid]
        
    }else{
        high=mid-1
    }
}
return -1





}


const recursiveBinarySearch=()=>{

    
}





const result= binarySerch([2,5,6,7,9,10,11],11)
console.log(result)

const result1= recursiveBinarySearch();



