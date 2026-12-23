

const binarySearch=(arr,target)=>{
    let left=0;

}
const  result=binarySearch([1,2,3,4,5],3);




const  romanToInt=(str)=>{
        const romanMap= new Map();

        romanMap.set('I', 1);
        romanMap.set('V', 5);
        romanMap.set('X', 10);
        romanMap.set('L', 50);
        romanMap.set('C', 100);
        romanMap.set('D', 500);
        romanMap.set('M', 1000);
        let result=0;
        
        for(let i=0; i<str.length;i++){

            if(str[i]>str[i-1]){
                result+=romanMap.get(str[i]);
            }
            else{
                result+= randomMap.get(str[i])-randomMap.get(str[i-1])
            }
        }


        return result;

}


const result2=romanToInt("XIV");    
console.log(result2)


//not any number should repeat more than 3 
// if smaller value is just before  current element than minus it from current element value