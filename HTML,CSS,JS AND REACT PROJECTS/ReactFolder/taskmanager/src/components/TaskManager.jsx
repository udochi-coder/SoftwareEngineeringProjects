import React, {useState, useEffect} from 'react';

import styles from "./taskManager.module.css"
import {mockTaskManager} from "./mockTaskManager"

const TaskManager= () => {


    const [tasks,setTasks]=useState([])

   useEffect( () => {
   async function fetchTask() {
        try{
            const data=await mockTaskManager()
            setTasks(data)
           
        }catch (error) {
            console.log(error)
        }
    }
    fetchTask()
   },[])



  return (
    <>
    <div className={styles.wrapper}>
        <header>
            <div className={styles.pagebanner}>
                <h1 className={styles.title}>Planned Task Manager</h1>

                <form className={styles.searchtasks}>
                    <input type="text" placeholder="Search tasks..." />
                </form>
            </div>
        </header>

        <div className={styles.tasklist}>
            <h2 className={styles.title}>Tasks to Do</h2>

            <ul>
                {
                   
                tasks.map((task,index)=>(
                    <li key ={index}>
                        <span className={styles.name}>{task}</span>
                        <span className={styles.delete}>delete</span>                       
                    </li>
            
                ))
                 
                }
                
               {/* <li>
                    
                   <input type="checkbox" className="task1" name="task1" value="task"/>
                   <span className={styles.name}>Do My Makeup</span>
                    <span className={styles.delete}>delete</span>
                </li>

                

                <li>
                     <input type="checkbox" className="task1" name="task1" value="task"/>
                    <span className={styles.name}>Buy Skincare</span>
                    <span className={styles.delete}>delete</span>
                </li>

                <li>
                     <input type="checkbox" className="task1" name="task1" value="task"/>
                    <span className={styles.name}>Go to a Grocery Store</span>
                    <span className={styles.delete}>delete</span>
                </li>

                <li>
                    <input type="checkbox" className="task1" name="task1" value="task"/>
                    <span className={styles.name}>Love Myself More</span>
                    <span className={styles.delete}>delete</span>
                </li> */}
            </ul>
        
        </div>

        <form className={styles.addtask}>
            <input type="text" placeholder="Add a task..." />
            <button>Add</button>
        </form>

    </div>

    </>
    )

  
}

export default TaskManager
