import React, { useState } from 'react';
import styles from "./Fetch.module.css";

function Fetch() {
    const [answer, setAnswer] = useState("");
    const [question, setQuestion] = useState("");

    async function handleClick() {
        const response = await fetch("http://localhost:8080/ask", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ question: question })
        });

        const data = await response.json();
        setAnswer(data.candidates[0].content.parts[0].text);
        setQuestion("");
    }

    function handleChange(e) {
        setQuestion(e.target.value);
    }

    return (
        <>
            <div className={styles.outside}>
                <div className={styles.navbar}>
                    <h1 className={styles.heading}>AI chatbot</h1>
                </div>

                <div className={styles.middlebody}>
                    <div className={styles.askingquestion}>
                        <input 
                            placeholder="Ask your question" 
                            type="text" 
                            value={question} 
                            onChange={handleChange} 
                        />
                        <button className={styles.askbutton} onClick={handleClick}>Ask</button>
                    </div>

                    <div className={styles.answeringquestion}>
                        <p>{answer}</p>
                    </div>
                </div>

                <div className={styles.footer}>
                    <p></p>
                </div>
            </div>
        </>
    );
}

export default Fetch;
