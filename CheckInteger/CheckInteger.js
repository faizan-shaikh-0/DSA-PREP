const checkInteger = (num) => {
    if(num===0){
        return "Zero"
    }
    if(num>0){
        return "Positive"
    }
    if(num<0){
        return "Negative"
    }



}
const result = checkInteger(-5)
console.log(result)
