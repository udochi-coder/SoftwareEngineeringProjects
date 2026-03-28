const {Sorting, EvenNumSort, OtherNumSort, EvenOtherNumSort, TwoArraysSort}   =require('./Sort');


test ('returns an array of numbers sorted in descending order', () => {
    let arr=[5, 2, 9, 1, 5, 6];
    let expected=[9, 6, 5, 5, 2, 1];
    expect(Sorting(arr)).toEqual(expected);
})
test('returns an array of even numbers sorted in descending order', () => {
    let arr=[5, 2, 9, 1, 5, 6];
    let expected=[6, 2];
    expect(EvenNumSort(arr)).toEqual(expected);
})
test('returns another array of numbers sorted in descending order', () => {
    let array=[3, 0, 8, 7, 4];
    let expected=[8, 7, 4, 3, 0];
    expect(OtherNumSort(array)).toEqual(expected);
})
test('returns another array of even numbers sorted in descending order', () => {
    let array=[3, 0, 8, 7, 4];
    let expected=[8, 4, 0];
    expect(EvenOtherNumSort(array)).toEqual(expected);
})
test('returns a single array of even numbers from two arrays sorted in descending order', () => {
    let arr1=[5, 2, 9, 1, 5, 6];
    let arr2=[3, 0, 8, 7, 4];
    let expected=[8, 6, 4, 2, 0];
    expect(TwoArraysSort(arr1, arr2)).toEqual(expected);
})