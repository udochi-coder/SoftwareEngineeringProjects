const form = document.querySelector("form.example");
const input = form ? form.querySelector("input[name='search']") : null;
const productdiv = document.querySelector(".productsContainer");

const FAKE_STORE_URL = "https://fakestoreapi.com/products";
const DUMMY_SEARCH_URL = "https://dummyjson.com/products/search?q=";

const normalize = (value) => String(value || "").toLowerCase();

const displayProduct = (products) => {
  if (!productdiv) return;
  productdiv.innerHTML = "";

  if (!products.length) {
    productdiv.innerHTML = "<p>No results found.</p>";
    return;
  }

  products.forEach(({ title, price, description, image }) => {
    productdiv.innerHTML += `
      <div>
        <img src="${image}" width="600" height="500" alt="${title}">
        <div class="TitlePrice">
          <span>${title}</span>
          <span>&#8358; ${price}</span>
        </div>
        <span>${description}</span>
      </div>
    `;
  });
};

const fetchFakeStore = async (query) => {
  const response = await fetch(FAKE_STORE_URL);
  if (!response.ok) throw new Error("Fake Store API failed");
  const data = await response.json();
  const q = normalize(query);

  const filtered = data.filter((item) => {
    return [item.title, item.description, item.category]
      .map(normalize)
      .some((value) => value.includes(q));
  });

  return filtered.map((item) => ({
    title: item.title,
    price: item.price,
    description: item.description,
    image: item.image,
  }));
};

const fetchDummyJson = async (query) => {
  const response = await fetch(DUMMY_SEARCH_URL + encodeURIComponent(query));
  if (!response.ok) throw new Error("DummyJSON failed");
  const data = await response.json();
  const products = Array.isArray(data.products) ? data.products : [];

  return products.map((item) => ({
    title: item.title,
    price: item.price,
    description: item.description,
    image: item.thumbnail || (item.images ? item.images[0] : ""),
  }));
};

if (form && input) {
  form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const query = input.value.trim();
    if (!query) return;

    const results = [];
    const [fakeStoreResult, dummyResult] = await Promise.allSettled([
      fetchFakeStore(query),
      fetchDummyJson(query),
    ]);

    if (fakeStoreResult.status === "fulfilled") {
      results.push(...fakeStoreResult.value);
    }
    if (dummyResult.status === "fulfilled") {
      results.push(...dummyResult.value);
    }

    displayProduct(results);
  });
}
