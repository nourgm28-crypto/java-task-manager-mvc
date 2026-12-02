# Java Task Manager — MVC & Design Patterns

A lightweight **console-based task management application** written in Java. The project demonstrates the Model–View–Controller (MVC) architecture and three Gang of Four (GoF) design patterns: **Singleton**, **Observer**, and **Adapter**.

## Features

- Add tasks with a title and priority (`LOW`, `MEDIUM`, or `HIGH`)
- Mark tasks as completed
- Delete tasks
- View the current task list in the console
- Export the task list to a PDF file
- Receive automatic view updates when the task list changes

## Concepts Demonstrated

| Concept | Implementation |
| --- | --- |
| MVC | `model`, `view`, and `controller` packages separate responsibilities |
| Singleton | `TaskRepository` provides one shared repository instance |
| Observer | `TaskRepository` notifies registered `TaskObserver` objects; `ConsoleView` refreshes when tasks change |
| Adapter | `PdfTaskExporter` implements `TaskExporter` and adapts calls to `ThirdPartyPdfWriter` |

## Project Structure

```text
java-task-manager-mvc/
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── controller/
│   │   └── TaskController.java
│   ├── external/
│   │   └── ThirdPartyPdfWriter.java
│   ├── model/
│   │   ├── PdfTaskExporter.java
│   │   ├── Priority.java
│   │   ├── Task.java
│   │   ├── TaskExporter.java
│   │   ├── TaskObserver.java
│   │   └── TaskRepository.java
│   └── view/
│       └── ConsoleView.java
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) **14 or later** (JDK 17 recommended)
- A terminal or command prompt

No external libraries or build tools are required.

## Run the Application

### macOS / Linux

From the project root, run:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out app.Main
```

### Windows PowerShell

From the project root, run:

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out app.Main
```

## Using the Application

When the program starts, a menu is displayed:

```text
1) Add  2) Complete  3) Delete  4) Export PDF  0) Quit
```

Choose an option and follow the prompts. When exporting, enter a destination filename such as `tasks.pdf`.

## Notes

- Tasks are stored in memory; they are not persisted after the application exits.
- The PDF export is implemented by the included `ThirdPartyPdfWriter` demonstration class.
- This repository currently contains the application source code and does not include an automated test suite.

## Author

**Nourhane Gamouh**

This is an individual learning project developed to practice Java, MVC architecture, and object-oriented design patterns.
