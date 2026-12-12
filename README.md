# Java Quiz Generator

A simple Core Java application that automatically generates fill-in-the-blank multiple-choice quizzes from user-provided study material.

## About the Project

The **Java Quiz Generator** is a console-based application developed using Core Java. It reads content from a text file, identifies eligible words, and generates multiple-choice fill-in-the-blank questions.

Users can choose the number of questions they want to attempt and receive their final score after completing the quiz.

The project demonstrates fundamental Java programming concepts, including object-oriented programming, inheritance, polymorphism, collections, and file handling.

## Features

- Generates quizzes from a `.txt` study material file.
- Supports 3, 5, or 10 questions.
- Creates fill-in-the-blank multiple-choice questions.
- Randomizes question selection and answer options.
- Evaluates user responses automatically.
- Displays the final score.
- Handles file-related exceptions.

## Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming
- **Data Structures:** ArrayList
- **File Handling:** Java File I/O
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub

## Project Structure

```text
QuizGenerator/
│
├── Main.java
├── Question.java
├── FillBlankQuestion.java
├── Quiz.java
├── QuizGenerator.java
├── study_material.txt
├── .gitignore
└── README.md
```

## How It Works

1. The application reads study content from `study_material.txt`.
2. It processes the text and identifies eligible words for question generation.
3. The user selects the desired number of questions.
4. The application generates fill-in-the-blank questions with multiple options.
5. The user selects an answer for each question.
6. The application calculates and displays the final score.

## How to Run

### Prerequisites

- Java Development Kit (JDK) installed.
- Visual Studio Code or any Java-compatible IDE.

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/charitha1702/QuizGenerator.git
```

**2. Navigate to the project folder**

```bash
cd QuizGenerator
```

**3. Compile the Java files**

```bash
javac *.java
```

**4. Run the application**

```bash
java Main
```

## Sample Study Material

The application uses `study_material.txt` as its input source.

Example:

```text
Java is a popular programming language.
Java supports object oriented programming.
Inheritance is an important feature of Java.
Encapsulation provides data hiding.
Polymorphism allows multiple forms of behavior.
```

You can replace this content with your own study material.

## Core Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Classes and Objects | Question, Quiz, QuizGenerator |
| Encapsulation | Data members and methods |
| Inheritance | FillBlankQuestion extends Question |
| Polymorphism | Overridden question methods |
| File Handling | Reading study material |
| Collections | ArrayList |
| Exception Handling | Handling file-related errors |
| Randomization | Selecting questions and options |

## Limitations

- Question generation is based on keyword and sentence processing, not semantic understanding.
- The quality of generated questions depends on the supplied study material.
- Distractor options are selected from words in the source text and may not always be contextually meaningful.

## Future Enhancements

- Support additional question formats.
- Introduce difficulty levels.
- Add a graphical user interface.
- Improve distractor generation.
- Support additional input file formats.

## Author

**P S Charitha**

Computer Science and Engineering Student

GitHub: [charitha1702](https://github.com/charitha1702)

---

*Developed as a Core Java mini-project to demonstrate object-oriented programming and file-handling concepts.*
