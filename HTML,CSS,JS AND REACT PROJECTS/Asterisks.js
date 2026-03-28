function DiamondAsterisks(number) {
    let result = '';
    for (let count = 1; count <= number; count++) {
        result += ' '.repeat(number - count) + '*'.repeat(2 * count - 1) + '\n';
    }
    for (let counter= number - 1; counter >= 1; counter--) {
        result += ' '.repeat(number - counter) + '*'.repeat(2 * counter - 1) + '\n';
    }
    return result;
}

console.log(DiamondAsterisks(3));