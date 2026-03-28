function addtwo(arrays){
    let newArray=[];
    arrays.forEach((element )=> {
        let answer= element + 2;
        newArray.push(answer);

        
    });
    return newArray
}

module.exports={addtwo};