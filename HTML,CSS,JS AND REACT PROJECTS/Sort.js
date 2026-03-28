function Sorting(arr) {
    for(let count=0; count<arr.length; count++){
        for(let counter=count + 1; counter<arr.length; counter++){
                if(arr[count] < arr[counter]){
                    let temp = arr[count];
                    arr[count] = arr[counter];
                    arr[counter] = temp;
                }
                
            }
            
        }
    return arr;
        
    
}
function EvenNumSort(arr) {
    let sortedArr = Sorting(arr);
    let evenArr = [];
    for(let count=0; count<sortedArr.length; count++){
        if(sortedArr[count] % 2 === 0){
            evenArr.push(sortedArr[count]);
        }
    }
    return evenArr;
}
function OtherNumSort(array) {
   for(let count=0; count < array.length; count++){
        for(let counter=count + 1; counter < array.length; counter++){
                if(array[count] < array[counter]){
                    let temp = array[count];
                    array[count] = array[counter];
                    array[counter] = temp;
                }
                
            }
            
        }
    return array;
        
    
} 
function EvenOtherNumSort(array) {
    let sortedArr = OtherNumSort(array);
    let evenArr = [];
    for(let count=0; count<sortedArr.length; count++){
        if(sortedArr[count] % 2 === 0){
            evenArr.push(sortedArr[count]);
        }
    }
    return evenArr;
}

function TwoArraysSort(arr1, arr2) {
    let sortedArr1=EvenNumSort(arr1);
    let sortedArr2=EvenOtherNumSort(arr2);
    let sortedArr = [];
        for(let count=0; count<sortedArr1.length; count++){
        sortedArr.push(sortedArr1[count]);
        }
        for(let count=0; count<sortedArr2.length; count++){
        sortedArr.push(sortedArr2[count]);
        }
        for(let count=0; count<sortedArr.length; count++){
            for(let counter=count + 1; counter<sortedArr.length; counter++){
                if(sortedArr[count] < sortedArr[counter]){
                    let temp = sortedArr[count];
                    sortedArr[count] = sortedArr[counter];
                    sortedArr[counter] = temp;
                }
            }
        }
    
    return sortedArr;
}

    




module.exports = {Sorting, EvenNumSort, OtherNumSort, EvenOtherNumSort, TwoArraysSort};