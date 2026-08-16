# COMP2042 Coursework: Software Maintenance and Extension (2048 Game)

* **Student Name**: Fan Zhi Qing
* **Student ID**: 20480891
* **Module**: COMP2042 Developing Maintainable Software

---

## GitHub
* **Repository Link**: `https://github.com/moonrise1610/CW_Resit.git` (Replace with your actual GitHub repository URL)

---

## Compilation Instructions

Follow these step-by-step instructions to compile and run the application:

1. **Prerequisites**:
    * **Java Development Kit (JDK)**: OpenJDK 17, 21, or 22 installed and configured.
    * **JavaFX SDK**: Managed via Maven/Gradle or configured in IDE project structure.
    * **IDE**: IntelliJ IDEA (recommended) or Eclipse.

2. **Opening the Project**:
    * Launch IntelliJ IDEA.
    * Select **File** > **Open...** and select the root directory of the project.
    * Allow the IDE to import the project and index dependencies.

3. **Running the Application**:
    * Navigate to `src/main/java/com/game2048/controller/Main.java`.
    * Right-click `Main.java` and select **Run 'Main.main()'**.

4. **Running JUnit Tests**:
    * Navigate to `src/test/java`.
    * Right-click the `java` directory (or specific test classes `BoardTest.java`, `AccountTest.java`, `ScoreManagerTest.java`) and click **Run 'Tests in 'java''**.

---

## Implemented and Working Properly

1. **MVC Architecture & Package Restructuring**:
    * Restructured the monolithic legacy codebase into a clean Model-View-Controller (`controller`, `model`, `view`) architecture adhering to Single Responsibility and Separation of Concerns principles.

2. **Interactive Welcome Screen (`WelcomeScene`)**:
    * Added a dedicated landing screen featuring an animated mini $2\times 2$ preview board, styled title, "Play" button, and "Quit" button.

3. **Persistent High-Score Tracking (`ScoreManager`)**:
    * Displays the all-time personal best score in a dedicated "BEST" score box alongside the active "SCORE" box.
    * Automatically saves and retrieves the highest score across game sessions using local binary storage (`highscore.dat`).

4. **Dynamic Tile Animations & Visual Polish (`Cell`)**:
    * Implemented smooth JavaFX scale transitions for newly spawned tiles and tile merges to enhance visual feedback and gameplay feel.

5. **In-Game Pause & Control System (`GameScene`)**:
    * Integrated a modal pause overlay menu accessible via the UI button or keyboard shortcuts (`P` / `ESC`), displaying current session statistics with options to Resume, Restart, return to Home, or Quit.

6. **Refined Victory & Game Over Handling (`EndGame`)**:
    * Modularized game-ending states using singleton overlay displays that allow restarting or returning home without crashing or freezing.

7. **Comprehensive Unit Testing Suite (`JUnit 5`)**:
    * Built unit test suites verifying core board logic, tile mechanics, score management, and account comparisons independently from UI rendering.

---

## Implemented but Not Working Properly

* *None*. All implemented features (Welcome Screen, persistent score tracking, tile animations, pause overlay, and game-over handling) have been tested and are working without known bugs.

---

## Features Not Implemented

1. **Audio / Sound Effects**:
    * Sound effects for sliding and tile merges were planned but excluded to maintain strict cross-platform compatibility across operating systems without external native audio codec dependencies.

2. **Networked Multiplayer Mode**:
    * Real-time network gameplay was excluded to focus development time on code maintainability, clean MVC separation, and comprehensive testing.

---

## New Java Classes

1. **`com.game2048.model.ScoreManager`**:
    * **Location**: `src/main/java/com/game2048/model/ScoreManager.java`
    * **Purpose**: Handles local persistence and real-time validation of the all-time high score.

2. **`com.game2048.view.WelcomeScene`**:
    * **Location**: `src/main/java/com/game2048/view/WelcomeScene.java`
    * **Purpose**: Renders the welcome landing menu with an animated mini-grid preview and game start/exit controls.

3. **`com.game2048.view.MainBridge`**:
    * **Location**: `src/main/java/com/game2048/view/MainBridge.java`
    * **Purpose**: Provides a decoupled navigation bridge for transitioning between welcome, gameplay, and end-game scenes.

4. **`com.game2048.model.BoardTest`**:
    * **Location**: `src/test/java/com/game2048/model/BoardTest.java`
    * **Purpose**: Automated JUnit 5 test suite verifying board initialization, score resets, and win/loss states.

5. **`com.game2048.model.ScoreManagerTest`**:
    * **Location**: `src/test/java/com/game2048/model/ScoreManagerTest.java`
    * **Purpose**: Automated JUnit 5 test suite verifying high score validation and updates.

6. **`com.game2048.model.AccountTest`**:
    * **Location**: `src/test/java/com/game2048/model/AccountTest.java`
    * **Purpose**: Automated JUnit 5 test suite validating user account creation, fallback handling, score accumulation, and sorting.

---

## Modified Java Classes

1. **`Main.java` (`com.game2048.controller`)**:
    * **Modifications**: Refactored entry point to delegate scene display directly to `WelcomeScene` instead of directly loading hardcoded game elements.
    * **Rationale**: Eliminates bloated initialization in the main driver and decouples lifecycle management.

2. **`Board.java` (`com.game2048.model`)**:
    * **Modifications**: Encapsulated board fields, separated movement and merging logic, and added getters/setters for testing.
    * **Rationale**: Improves testability, maintainability, and removes direct UI coupling from the core mathematical model.

3. **`Cell.java` (`com.game2048.model`)**:
    * **Modifications**: Added JavaFX `ScaleTransition` animations for tile creation/merging and cleaned up color mapping logic.
    * **Rationale**: Provides responsive visual feedback during gameplay and improves graphical consistency.

4. **`GameScene.java` (`com.game2048.view`)**:
    * **Modifications**: Redesigned UI layout to include separate BEST and SCORE boxes, scaled control buttons, and integrated the modal pause menu.
    * **Rationale**: Delivers a cleaner, modern interface while separating input event filtering from model calculations.

5. **`EndGame.java` (`com.game2048.view`)**:
    * **Modifications**: Refactored game-over and win screens into structured overlay modals using the Singleton pattern.
    * **Rationale**: Prevents memory leaks from creating redundant scene instances and provides seamless restart transitions.

---

## Unexpected Problems

1. **JavaFX Thread and Key Event Capture During Pause**:
    * *Problem*: When opening the pause overlay, keyboard arrow events were still being consumed by underlying game handlers, causing unintended tile shifts while paused.
    * *Resolution*: Implemented an input state guard (`isPaused`) within `handleKeyPress` in `GameScene` to immediately ignore movement inputs when paused.

2. **Scene Transition Memory Leaks**:
    * *Problem*: Switching back and forth between the Welcome screen and active GameScene caused root nodes to duplicate.
    * *Resolution*: Created `MainBridge` to properly clean up and re-instantiate fresh root nodes upon scene transitions.