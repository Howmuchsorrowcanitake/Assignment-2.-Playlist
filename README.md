# Assignment-2.-Playlist
# Playlist Management System

## 1. Program Description

This project is a  Playlist Management System which allows users to create playlists, add and remove songs, change their order, and track listening statistics. The program uses three main classes: Artist, Song, and Playlist. Each class demonstrates object-oriented programming concepts such as encapsulation, constructors, private fields, and methods. The project uses arrays to store songs instead of dynamic collections such as ArrayList. It also includes a main program and a testing class to demonstrate and verify the functionality.

### UML Class Diagram

The UML class diagram illustrates the structure of the three main classes, their attributes, methods, and relationships.

![UML Class Diagram](docs/classes(1).png)

## 3. How to Compile and Run

### Requirements
- Java Development Kit (JDK) 17 or newer.
- A Java IDE such as IntelliJ IDEA, or a terminal.

### Compile the project

Open the terminal in the project directory and execute:

```bash
javac -d out src/*.java
```

This compiles all Java source files and places the generated `.class` files inside the `out` directory.

### Run the main program

```bash
java -cp out Main
```

### Run the tests

```bash
java -cp out LabTests
```

The test program checks different methods and input conditions in the classes and displays the number of passed and failed tests.

## 4. Screenshots

The following screenshots demonstrate the program's execution and testing results.

### Main Program Output

![Main Program Output](docs/main1.png)
![Main Program Output](docs/main2.png)

### Test Results

![Test Results](docs/labtests.png)

### UML Diagram
<img width="2550" height="780" alt="classes (1)" src="https://github.com/user-attachments/assets/9964cbdb-5265-467e-a9cb-1b6d069d8656" />

## 5. Questions and Answers

### Q1. Why can `getArtist()` return the original Artist object, while `getSongs()` must return a new array?

The getArtist() method returns the Artist object because the `Song` class is designed to store a reference to an Artist. Returning this object allows other parts of the program to access its public methods without directly accessing its private fields.
However, getSongs() must return a new array to protect the internal array of the Playlist class. If the original array were returned, external code could modify its elements and affect the playlist directly.
The new array contains references to the same Song objects, but changes to the returned array itself do not affect the original array. This is an example of a shallow copy.

### Q2. Why is the relationship between Playlist and Song represented as aggregation?

Aggregation represents a relationship in which one object contains or uses other objects, but those objects can exist independently.
A Song can exist without belonging to a Playlist. Therefore, deleting a playlist does not necessarily mean that its songs must also be deleted.
This is why aggregation is appropriate for the relationship between Playlist and Song.

### Q3. Describe one bug encountered during development and how it was fixed.

One bug occurred in the `moveUp()` method of the Playlist class.

Initially, the condition for checking an invalid index used `index > count` instead of `index >= count`. This allowed an index equal to the number of songs to pass the validation, even though that position was outside the occupied part of the array.

The condition was corrected to:

```java
if (index <= 0 || index >= count) {
    return false;
}
```

This ensures that the method only accepts valid indexes and prevents accessing an empty array position.

## 6. Testing

The `LabTests` class contains tests for the functionality of the Artist, Song, and Playlist classes.

The tests cover:

- Normal operations, such as adding and removing songs.
- Boundary conditions, such as an empty playlist or a playlist at full capacity.
- Invalid inputs, such as null songs and out-of-range indexes.
- The `getSongs()` method, including verification that it returns a separate array.

The test results are displayed in the terminal when `LabTests` is executed.

## 7. AI Usage Disclosure

ChatGPT was used as an educational assistant. It helped explain Java concepts, clarify method logic, identify and correct programming mistakes.
