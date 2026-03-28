let taskList=document.querySelector("#task-list ul");
let addTaskForm=document.querySelector("#add-task");

console.log(taskList);
taskList.addEventListener("click",(event)=>{
    if(event.target.className === "delete"){
        let li=event.target.parentElement;
        li.remove();
    }

})
addTaskForm.addEventListener("submit",(event)=>{
    event.preventDefault();
    let value=document.querySelector("#add-task input").value.trim();
   

    let liTag=document.createElement("li");

    let firstSpanTag=document.createElement("span");
    let secondSpanTag=document.createElement("span");


    firstSpanTag.textContent= value;
    secondSpanTag.textContent= "delete";

    firstSpanTag.classList.add("name");
    secondSpanTag.classList.add("delete");

    liTag.appendChild(firstSpanTag);
    liTag.appendChild(secondSpanTag);
    
    taskList.append(liTag);

    addTaskForm.reset();    
    
    
})

