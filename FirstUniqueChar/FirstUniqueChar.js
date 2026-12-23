var firstUniqChar = function(s) {

    for (let i = 0; i < s.length; i++) {

        let count = 0;

        for (let j = 0; j < s.length; j++) {

            if (s[i] === s[j]) {
                count++;
            }
        }

        if (count === 1) {
            return i;
        }
    }

    return -1;
};

var firstUniqCharOptimal = function(s) {
    const map = new Map();
    for(let i of s){
        if(map.has(i)){
            map.set(i,map.get(i)+1)
        }else{
            map.set(i,1);
        }
    }
    for(let i=0; i<s.length;i++){
        if(map.get(s[i])===1){
            return  i;
        }
    }
   
    return -1;
};
var firstUniqCharBest = function(s) {
    const freq = new Array(26).fill(0);

    for (let ch of s) {
        freq[ch.charCodeAt(0) - 97]++;
    }

    for (let i = 0; i < s.length; i++) {
        if (freq[s.charCodeAt(i) - 97] === 1) {
            return i;
        }
    }

    return -1;
};



const result = firstUniqChar("loveleetcode");
const result1 = firstUniqCharOptimal("loveleetcode");
const result2=firstUniqCharBest("loveleetcode");

console.log(result); // 2
console.log(result1); // 2
console.log(result2); //2



