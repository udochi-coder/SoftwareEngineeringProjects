function getTasks() {
  return JSON.parse(localStorage.getItem("worktasks")) || [];
}

function saveTasks(worktasks) {
  localStorage.setItem("worktasks", JSON.stringify(worktasks));
}


function addTask(taskText) {
  const tasks = getTasks();

  
  tasks.push(taskText);

  
  saveTasks(tasks);

  
  const ul = document.querySelector("#task-list ul");
  createTaskElement(taskText, ul);
}

function removeTask(taskText) {
  let tasks = getTasks();

  
  tasks = tasks.filter(task => task !== taskText);

  saveTasks(tasks);

  displayTasks(); 
}


let taskList = document.querySelector("#task-list");
let addTaskForm = document.getElementById("add-task");
let searchInput = document.querySelector("#search-tasks input");


function createTaskElement(taskText, parent) {
  let liTag = document.createElement("li");
  let firstSpanTag = document.createElement("span");
  let secondSpanTag = document.createElement("span");
  let checkbox = document.createElement("input");
  

  checkbox.type = "checkbox";


  firstSpanTag.textContent = taskText;
  secondSpanTag.textContent = "delete";

  firstSpanTag.classList.add("name");
  secondSpanTag.classList.add("delete");

  liTag.appendChild(checkbox);
  liTag.appendChild(firstSpanTag);
  liTag.appendChild(secondSpanTag);

  parent.appendChild(liTag);
}


function displayTasks() {
  const ul = document.querySelector("#task-list ul");
  ul.innerHTML = "";

  const tasks = getTasks();

  tasks.forEach(task => {
    createTaskElement(task, ul);
  });
}

taskList.addEventListener("click", (event) => {
  if (event.target.classList.contains("delete")) {
    let li = event.target.parentNode;

    // IMPORTANT: get correct text
    let taskText = li.querySelector(".name").textContent;

    removeTask(taskText);
  }
});

addTaskForm.addEventListener("submit", (event) => {
  event.preventDefault();

  let input = addTaskForm.querySelector("input").value.trim();
  if (input === "") return;

  addTask(input); 
  addTaskForm.reset();
});

searchInput.addEventListener("keyup", (event) => {
  let searchValue = event.target.value.toLowerCase();
  let tasks = document.querySelectorAll("#task-list ul li");

  tasks.forEach((task) => {
    let taskName = task.querySelector(".name").textContent.toLowerCase();

    if (taskName.startsWith(searchValue)) {
      task.style.display = "flex";
    } else {
      task.style.display = "none";
    }
  });
});

document.addEventListener("DOMContentLoaded", displayTasks);