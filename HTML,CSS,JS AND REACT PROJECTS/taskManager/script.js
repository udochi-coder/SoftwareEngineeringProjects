// let wrapper = document.getElementById("wrapper")
// console.log(wrapper)

// let title = document.getElementsByClassName("title")
// console.log(Array.isArray(title) )
// console.log(title) //this is not an array

// let litag = document.getElementsByTagName("li")
// console.log(litag)

// let wrap = document.querySelector("#wrapper")
// let tit = document.querySelector(".title")
// let tag = document.querySelectorAll("li")

// console.log(wrap)
// console.log(tit)
// console.log(tag)

let taskList = document.querySelector("#task-list ul")
let addTaskForm = document.getElementById("add-task")
let searchInput = document.querySelector("#search-tasks input");

taskList.addEventListener("click",(event)=>{
    console.log(event)
    if(event.target.classList.contains("delete")){
        let li = event.target.parentNode
        li.remove()
    }
})

addTaskForm.addEventListener("submit",(event)=>{
    event.preventDefault()

      let input = addTaskForm.querySelector("input").value.trim();
     if(input === "") return;

    let liTag = document.createElement("li")
    let firstSpanTag = document.createElement("span")
    let secondSpanTag = document.createElement("span")

    firstSpanTag.textContent = input
    secondSpanTag.textContent = "delete"

    firstSpanTag.classList.add("span")
    secondSpanTag.classList.add("delete")

    liTag.appendChild(firstSpanTag)
    liTag.appendChild(secondSpanTag)


    taskList.append(liTag)
    addTaskForm.reset()
})

searchInput.addEventListener("keyup",(event)=>{
    let searchValue = event.target.value.toLowerCase();
    let tasks = taskList.querySelectorAll("li")
    tasks.forEach((task)=>{
        let taskName = task.firstElementChild.textContent.toLowerCase()

        if(taskName.startsWith(searchValue)){
            task.style.display="flex"
        }else{
            task.style.display = "none"
        }

    })

})
