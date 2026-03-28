function display_elements(arr) {
    let newArray=[];
    for(let count=0; count< arr.length; count++){
        newArray.push(arr[count]);
    }
    return newArray;
}

function Sum_of_slide_count_display(arr) {
    let elements=display_elements(arr);
    let sum=0;
    let Array=[];
    let highestSum=0;
    for(let count=0; count<elements.length - 2; count++){
        sum=elements[count] + elements[count + 1] + elements[count + 2];
        if(sum > highestSum){
            highestSum=sum;
            Array=[elements[count], elements[count + 1], elements[count + 2]];
        }
        
    }
    return Array;
}


console.log(Sum_of_slide_count_display([2,1,5,6,2,1]));
    