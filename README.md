# 0&1 BitwiseBlitz: Bitwise Operator Practice Game
**Date Completed:** October 30, 2024  
**Course:** CS3  

---

## Project Overview
This program allows users to **practice bitwise operations** in Java.
It generates random equations of the form:
```bash
(random integer (0-10)) (random bitwise operator) (random integer (0-10)) == (result)
```
One element of the equation is randomly replaced with a **blank** (__), and the user must fill in the missing part. The program checks whether the user’s answer is **correct and provides feedback.**

---

## Features
-Generates random **bitwise equations** for practice<br>
-Supports operators: |, &, ^, <<<br>
-**Randomly** blanks numbers, operators, or results<br>
-Displays correct answers when the user is incorrect<br>
-Continues generating problems **until the user quits**<br>

---

## How It Works

1. The program displays a random equation with one missing element:
```bash
[random integer] __ [random integer] == [result]
```
2. The user inputs an answer to fill the blank:<br>

    - If a number is missing, type an integer
    - If an operator is missing, type one of `|`, `&`, `^`, `<<`

3. The program checks the answer:

    - If correct: prints `"That works!"`

    - If incorrect: prints `"That doesn’t work. (Possible Answer: X)"`

4. The program loops to generate the next problem until the user types `q` to quit.
---

## INPUT / OUTPUT (lines beginning with -> represent user input)

Fill in the blanks!

8 __ 9 == 1

-> ^

That works!    	(Possible Answer: ^)

2 << 0 == __

-> 3

That doesn’t work.	(Possible Answer: 2)

0 __ 5 == 5

-> |

That works!		(Possible Answer: ^)

---

## Classes Overview

### **Bitwise.java**
Handles:

-Generating random numbers and operators

-Randomly selecting which part of the equation is blank

-Validating user input

-Checking if the user’s answer is correct 

---

## How to Run
1. Clone Git Repo
```bash
git clone https://github.com/veda-rabishanker/0and1BitwiseBlitz.git
```
2. Compile the Java files:  
```bash
javac Bitwise.java 
```
3. Run the file:
```bash
java Bitwise
