const{addtwo}=require('./classwork');

test('test that add two works ', () => {
    let arrays=[4,2,3];
    let result=addtwo(arrays);
  expect(result).toEqual([6,4,5]);
});