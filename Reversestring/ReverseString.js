const reverseString = (str) => {
   const newStr= str.split(" ")
    .map((word) => word.split("").reverse().join(""))

   return  newStr.join(" ");

};

const result = reverseString("Hello World");


console.log(result)