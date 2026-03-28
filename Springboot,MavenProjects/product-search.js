const form = document.getElementById("search-form");
const queryInput = document.getElementById("query");
const resultsEl = document.getElementById("results");
const statusEl = document.getElementById("status");
const searchBtn = document.getElementById("search-btn");

const currency = new Intl.NumberFormat("en-US", {
  style: "currency",
  currency: "USD",
  maximumFractionDigits: 2,
});

const normalize = (value) => String(value || "").toLowerCase();

const setStatus = (message) => {
  statusEl.textContent = message;
};

const clearResults = () => {
  resultsEl.textContent = "";
};

const createCard = (product) => {
  const card = document.createElement("div");
  card.className = "card";

  const img = document.createElement("img");
  img.src = product.image || "";
  img.alt = product.title;

  const title = document.createElement("div");
  title.className = "title";
  title.textContent = product.title;

  const meta = document.createElement("div");
  meta.className = "meta";

  const price = document.createElement("span");
  price.textContent = currency.format(product.price || 0);

  const badge = document.createElement("span");
  badge.className = "badge";
  badge.textContent = product.source;

  meta.append(price, badge);

  const availability = document.createElement("div");
  availability.className = "meta";
  availability.textContent = product.availability || "Availability: Unknown";

  const desc = document.createElement("div");
  desc.className = "desc";
  desc.textContent = product.description || "";

  card.append(img, title, meta, availability, desc);
  return card;
};

const fetchFakeStore = async (query) => {
  const res = await fetch("https://fakestoreapi.com/products");
  if (!res.ok) {
    throw new Error("Fake Store API request failed");
  }
  const data = await res.json();
  const q = normalize(query);

  const filtered = data.filter((item) => {
    return [item.title, item.description, item.category]
      .map(normalize)
      .some((value) => value.includes(q));
  });

  return filtered.map((item) => ({
    source: "FakeStoreAPI",
    title: item.title,
    price: item.price,
    description: item.description,
    image: item.image,
    availability:
      item.rating && typeof item.rating.count === "number"
        ? `Availability: ${item.rating.count > 0 ? "In stock" : "Limited"} (ratings: ${item.rating.count})`
        : "Availability: Unknown",
  }));
};

const fetchDummyJson = async (query) => {
  const url = `https://dummyjson.com/products/search?q=${encodeURIComponent(query)}`;
  const res = await fetch(url);
  if (!res.ok) {
    throw new Error("DummyJSON request failed");
  }
  const data = await res.json();
  const products = Array.isArray(data.products) ? data.products : [];

  return products.map((item) => ({
    source: "DummyJSON",
    title: item.title,
    price: item.price,
    description: item.description,
    image: item.thumbnail || (Array.isArray(item.images) ? item.images[0] : ""),
    availability: typeof item.stock === "number"
      ? `Availability: ${item.stock > 0 ? "In stock" : "Out of stock"} (stock: ${item.stock})`
      : item.availabilityStatus
        ? `Availability: ${item.availabilityStatus}`
        : "Availability: Unknown",
  }));
};

form.addEventListener("submit", async (event) => {
  event.preventDefault();
  const query = queryInput.value.trim();

  if (!query) {
    setStatus("Enter a product name or category.");
    return;
  }

  clearResults();
  setStatus("Searching... fetching from FakeStoreAPI and DummyJSON.");
  searchBtn.disabled = true;

  const [fakeStoreResult, dummyResult] = await Promise.allSettled([
    fetchFakeStore(query),
    fetchDummyJson(query),
  ]);

  const products = [];
  const errors = [];

  if (fakeStoreResult.status === "fulfilled") {
    products.push(...fakeStoreResult.value);
  } else {
    errors.push(fakeStoreResult.reason?.message || "Fake Store API error");
  }

  if (dummyResult.status === "fulfilled") {
    products.push(...dummyResult.value);
  } else {
    errors.push(dummyResult.reason?.message || "DummyJSON error");
  }

  if (products.length === 0) {
    setStatus(errors.length ? errors.join(" | ") : "No products found.");
  } else {
    setStatus(
      errors.length
        ? `Showing ${products.length} results. Errors: ${errors.join(" | ")}`
        : `Showing ${products.length} results.`
    );
  }

  products.forEach((product) => {
    resultsEl.appendChild(createCard(product));
  });

  searchBtn.disabled = false;
});
