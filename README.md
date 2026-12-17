# Campus Navigation System

A Java application that helps users find the shortest path between buildings on a campus.

## Features

- Find the shortest path between two campus locations using **Dijkstra's algorithm**
- Graphical user interface (GUI) to use the app easily
- Search history to remember previous searches
- Building search using a Binary Search Tree
- Campus data stored in a **MySQL** database

## Data Structures

All main data structures are built from scratch, without using Java's ready-made collections:

- Array List
- Linked List
- Stack
- Priority Queue
- Hash Map
- Hash Set
- Binary Search Tree

## Technologies

- Java
- [GUI: Swing or JavaFX]
- MySQL
- JDBC (to connect Java with MySQL)

## Project Structure

| File | Purpose |
|------|---------|
| `MainGUI.java` | Main window of the application |
| `CampusGraph.java` | Graph of campus buildings and paths |
| `PathFinder.java` | Dijkstra's shortest path algorithm |
| `BuildingBST.java` | Binary Search Tree of buildings |
| `DBHelper.java` | MySQL connection and queries |
| `SearchHistory.java` | Stores previous searches |

## How to Run

1. Install Java JDK and MySQL.
2. Clone this repository.
3. Create the database in MySQL and add your own username and password in `DBHelper.java`.
4. Add the MySQL JDBC driver (Connector/J) to the project.
5. Compile and run `MainGUI.java`.

## What I Learned

- How Dijkstra's algorithm works in a real project
- How to build data structures from scratch
- How to connect a Java program to a MySQL database using JDBC

## Author

Syed Kaleem, Software Engineering student at COMSATS University Islamabad, Abbottabad Campus
