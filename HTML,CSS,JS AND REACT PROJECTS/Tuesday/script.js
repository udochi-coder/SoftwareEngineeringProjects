const PRODUCT_URL= "https://dummyjson.com/products";



const getProducts = async (url) =>{
    try{
        const response=await fetch(url);
        const data=await response.json();
        displayProduct(data.products);
        console.log(data);
    }
    catch(error){
        console.log(error);
    }
    

    }
getProducts(PRODUCT_URL);


const productdiv=document.querySelector(".productsContainer")

function displayProduct(products){
    products.forEach((product) =>{
        const{price,description,title,images} = product;
        productdiv.innerHTML +=`
        <div>
        <img src="${images[0]}" width=600 height=500 alt="a picture">
        <div class="TitlePrice">
            <span>${title}</span>
            <span> &#8358 ${price}</span>
            </div>
            <span>${description}</span>
            </div>
        
        
        
        
        `
        });



}