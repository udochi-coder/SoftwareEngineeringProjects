const {greaterThan,addScores,Squares,Books,timeSchedule,Expense,shoppingList,getExpensiveOrders,getDiscountedProducts} = require('./Taskone');

test ('returns an array of scores greater than or equal to 70', () => {
    let testScores = [90, 85, 70, 60, 55,80,40,50,90,20];
    let expected = [90, 85, 70, 80, 90];
    expect(greaterThan(testScores)).toEqual(expected);

})
test('returns an array of scores with 5 added to each score', () => {
    let testScores=[85, 92, 78, 88, 95];
    let expected=[90, 97, 83, 93, 100];
    expect(addScores(testScores)).toEqual(expected);
})
test('returns an array of the squares of the numbers', () => {
    let numbers=[2,4,6,8,10];
    let expected=[4,16,36,64,100];
    expect(Squares(numbers)).toEqual(expected);
})
test('returns a map of books and their authors', () => {
    let expected=new Map([['Adire', "Emily"], ['The Great Gatsby', "Jack"], ['The Alchemist', "Sophia"], ['To Kill a Mockingbird', "Daniel"]]);
    expect(Books).toEqual(expected);
})
test ('returns an array of times that are in the PM', () => {
    let Times=["9:00 AM", "12:00 PM", "3:00 PM", "6:00 PM", "9:00 PM"];
    let expected=["12:00 PM", "3:00 PM", "6:00 PM", "9:00 PM"];
    expect(timeSchedule(Times)).toEqual(expected);
})
test('returns the total expenses for each category', () => {
    let expected=380;
    let sum=0;
    for (const value in Expense){
        sum+=Expense[value];
    }   
    expect(sum).toEqual(expected);
})
test('returns a map of student scores', () => {
    let studentScores= new Map([['A', 95], ['C', 78], ['B', 85], ['D', 60], ['F', 45],['A',92]]);
    let expected=new Map([['A', 95], ['C', 78], ['B', 85], ['D', 60], ['F', 45],['A',92]]);
    expect(studentScores).toEqual(expected);
})
test('returns an array of healthy items from the shopping list', () => {
    let items=[
        {name: "apple", isHealthy: true},
        {name: "banana", isHealthy: true},
        {name: "cookie", isHealthy: false},
        {name: "carrot", isHealthy: true},
        {name: "cake", isHealthy: false}
    ];
    let expected=[
        {name: "apple", isHealthy: true},
        {name: "banana", isHealthy: true},  
        {name: "carrot", isHealthy: true}
    ];
    expect(shoppingList(items)).toEqual(expected);
})
test('returns an array of expensive orders with their total price', () => {
    let orders = [
        { id: 1, items: [{ price: 25, quantity: 2 }, { price: 15, quantity: 3 }] },
        { id: 2, items: [{ price: 100, quantity: 1 }, { price: 25, quantity: 2 }] },
        { id: 3, items: [{ price: 30, quantity: 1 }] },
    ];

    let expected = [
        { id: 2, total: 150 }
    ];

    expect(getExpensiveOrders(orders)).toEqual(expected);
});
test('returns an array of discounted products with their discounted price', () => {
    let products =  [ 
		{ name: "Laptop", price: 1200 }, 
		{ name: "Phone", price: 600 },
	 	{ name: "Mouse", price: 25 }, 
		{ name: "Monitor", price: 200 } 
	      ];
    let expected = [
        { name: "Laptop", originalPrice: 1200, discountedPrice: 1080 },
        { name: "Phone", originalPrice: 600, discountedPrice: 540 },
        { name: "Monitor", originalPrice: 200, discountedPrice: 180 }
    ];
    expect(getDiscountedProducts(products)).toEqual(expected);
})