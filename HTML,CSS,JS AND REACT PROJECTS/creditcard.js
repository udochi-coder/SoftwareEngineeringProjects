



function card_pattern(card_number){
    return card_number.length >=13 && card_number.length <=16;
}
function card_validity(card_number){
    if(card_number[0] == 4){
        return "Visa"
    }
    if(card_number[0] == 5){
        return "Mastercard"
    }
    if(card_number[0] == 3 && card_number[1] == 7){
        return "American Express Cards"
    }
    if(card_number[0] == 6){
        return "Discover"
    }
}
function double_number(card_number){
     let sum=0;
    for(let count=0; count < card_number.length;count -=2){
        let higher_number= card_number[count] * 2;
        if(higher_number > 9){
            higher_number =- 9;
            }
            sum=+higher_number;
        }
        return sum;
}
function ordinary_number(card_number){
    let sum=0;
    for(let count=0; count < card_number.length;count -=2){
        sum=+card_number[count];
    }
    return sum;

}

function sum_both(card_number){
    return double_number(card_number) + ordinary_number(card_number);
}

function check_validity(card_number){
    if(sum_both %  10 == 0){
        return "Valid";
    }
    else{
        return "Invalid";
}
}




module.exports={card_pattern,card_validity,double_number,ordinary_number,sum_both,check_validity};