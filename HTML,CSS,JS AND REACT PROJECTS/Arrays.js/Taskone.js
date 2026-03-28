function greaterThan(testScores){
    return testScores.filter((score) => (score >= 70))
}

const addScores = (testScores) => {
    let total=testScores.map((score) => (score + 5));
    return total;
}
const Squares = (numbers) => {
    let total=numbers.map((number) => (number * number));
    return total;
}
const Books = new Map([['Adire', "Emily"], ['The Great Gatsby', "Jack"], ['The Alchemist', "Sophia"], ['To Kill a Mockingbird', "Daniel"]]);
for (const [key, value] of Books){
    console.log(key, value);
}
function timeSchedule(Times){
    return Times.filter((time) => (time.endsWith("PM")));
}
const Expense = {
    "groceries": 150, "dining out": 100, "transportation": 50, "entertainment": 80

};
for (const value in Expense){
    console.log(value + ": $" + Expense[value]);
}
const studentScores= new Map([['A', 95], ['C', 78], ['B', 85], ['D', 60], ['F', 45],['A',92]]);
for (const [key, value] of studentScores){
    console.log(key, value);
}
function shoppingList(items){
    let newList = [];

    items.forEach((item) => {
        let answer = [item].filter((item) => item.isHealthy === true);
        newList.push(...answer);
    });

    return newList;
}
function getExpensiveOrders(orders) {
        return orders
    .map(order => {
      const total = order.items.reduce(
        (sum, item) => sum + item.price * item.quantity,
        0
      );

      return { id: order.id, total };
    })
    .filter(order => order.total > 100);
}


function getDiscountedProducts(products) {
  return products
    .filter(product => product.price > 50)
    .map(product => {
      const discountedPrice = product.price * 0.9;

      return {
        name: product.name,
        originalPrice: product.price,
        discountedPrice: discountedPrice
      };
    });
}


module.exports={greaterThan, addScores, Squares, Books, timeSchedule, Expense, studentScores, shoppingList, getExpensiveOrders, getDiscountedProducts};
