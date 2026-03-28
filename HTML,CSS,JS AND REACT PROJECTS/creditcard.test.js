const {card_pattern,card_validity,double_number,ordinary_number,sum_both,check_validity} = require('./creditcard'); 

test('test that card is valid ', () => {
  expect(card_validity('5399831619690403')).toBe("Mastercard");
});
test('test that card length is accurate' , () => {
    expect(card_pattern('5399831619690403')).toBe(true);
});
test('test that card is invalid', () => {
    expect(check_validity('5399831619690403789')).toBe("Invalid");
    
});
test()