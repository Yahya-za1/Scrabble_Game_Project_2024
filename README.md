

# **Milestone 4**

## **File Names**
* **ScrabbleFrame.java:**  Manages the main JFrame layout for the GUI, now enhanced with support for undo/redo functionality, saving and loading game states, and customizable board layouts.
* **ScrabbleEvent.java:** Handles user interactions and integrates undo/redo actions, save/load functionality, and board customization logic into the gameplay.
* **ScrabbleView.java:** Renders the UI elements, now including visual indicators for undo/redo operations and custom board configurations.
* **GameLogic.java:** Extended to support multiple-level undo/redo, save/load game states using Java Serialization, and dynamically load custom boards based on XML or JSON files.
* **Player.java:** Represents players, now tracking states for undo/redo functionality and adapting to custom board setups.
* **AILogic.java:** Works with customized boards and supports AI decisions in saved and loaded game states.
* **Title.java:** Defines individual letter tiles, now extended to work seamlessly with custom board configurations and serialized states.
* **Board.java:** Manages tile placement and game state, now supporting custom layouts through XML/JSON parsing, and integrates save/load and undo/redo mechanisms.
* **Dictionary.java:** Continues to validate words and provide suggestions, ensuring compatibility with game state saving/loading.

  
## **New Features and Updates**

**Multiple-Level Undo/Redo**

Implemented a stack-based system to allow players to undo and redo multiple actions.
The ScrabbleEvent and GameLogic classes were updated to track game states and support state transitions.
Visual feedback for undo/redo operations was added in ScrabbleView, ensuring players can easily understand the action history.


**Save/Load Features**

Game states can now be saved and loaded using Java Serialization, ensuring all critical game data, including board configurations, player tiles, scores, and turn history, are preserved.
The GUI includes buttons for saving and loading games, with clear instructions for file selection.
Error handling ensures corrupted or incompatible save files are detected and managed gracefully.

  
**Custom Boards**

Players can now define custom board layouts using XML files.
Premium squares (e.g., double/triple letter/word scores) can be customized and are dynamically rendered on the board.
The Board class was updated to parse XML files, validate configurations, and integrate them into gameplay.
Example XML and JSON configuration files are provided in the resources directory.
  
  
**Model Unit Testing and Data Validation (Model)**

Undo/Redo: Tests ensure all game states are accurately restored, even during complex gameplay sequences.
Save/Load: Tests validate that saved files are accurately deserialized, and all gameplay data is correctly restored.
Custom Boards: Tests verify that XML/JSON parsing is accurate and invalid configurations are gracefully rejected.

**Documentation and UML**

* **UML Diagrams:** The UML diagrams now include the new AILogic class and its integration with the Player, Dictionary, and Board components.
* **README:** The README file was expanded to highlight these new features and describe enhanced gameplay mechanics.
* **Design Changes:** Data structures were updated to handle special tile scoring and reset functionality, and player and board interactions were refined for smoother integration of the new features.
  
## **Breakdown of Responsibilities**

* Yahya Al Khateeb: Readme, Testing, Bug Fixes
* Salim Habbal: Undo/Redo Functionality
* Aziz Hamad: Custom boards
* James Tucker: Save/Load Features



