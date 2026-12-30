# EDA2 — Project 2 (Java / Maven)

Academic team project for **Data Structures and Algorithms II** (Equipo 09, Grupo 5 — Facultad de Ingeniería, UNAM). Included strictly as coursework evidence of data structures and OOP in Java, not as production work experience or a Spring Boot backend.

## Implemented Structures
- **AVL Tree** (`ArbolAVL.java`, `NodoAVL.java`)
- **Arithmetic Expression Tree** (`ArbolExpresionArit.java`, `NodoCaracter.java`, `NodoEnteros.java`)
- **Heap** (`Heap.java`)
- **Entry Point** (`Main.java`)

## Build & Run

### With `javac` (no Maven required)
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out (Get-ChildItem -Path src\main\java -Recurse -Filter *.java).FullName
java -cp out Main
```