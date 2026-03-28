const PRODUCT_URL = "https://fakestoreapi.com/products";

const productdiv = document.querySelector(".productsContainer");
const Searchdiv = document.querySelector("#example input");

let allProducts = [];

const getProducts = async (url) => {
  try {
    const response = await fetch(url);
    const data = await response.json();
    allProducts = data;
    displayProduct(allProducts);
  } catch (error) {
    console.log(error);
  }
};

getProducts(PRODUCT_URL);

function displayProduct(products) {
  productdiv.innerHTML = ""; 
  products.forEach((product) => {
    const { price, description, title, image } = product;
    productdiv.innerHTML += `
      <div class="product">
        <img src="${image}" width="300" height="300" alt="a picture">
        <div class="TitlePrice">
          <span class="product-title">${title}</span>
          <span>&#8358 ${price}</span>
        </div>
        <span>${description}</span>
      </div>
    `;
  });
}
Searchdiv.addEventListener("keyup", (event) => {
  event.preventDefault();
  const searchValue = event.target.value.toLowerCase().trim();

  const cards = productdiv.querySelectorAll(".product");
  cards.forEach((card) => {
    const title = card.querySelector(".product-title").textContent.toLowerCase();
    if (title.startsWith(searchValue)) {
      card.style.display = "block";
    } else {
      card.style.display = "none";
    }
  });
});