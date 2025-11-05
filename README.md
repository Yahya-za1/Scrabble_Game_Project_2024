# **Scrabble Game \- Milestone 1 \- README**

## **File Names**

* **Board.java:** Represents the game board and manages title placement.  
* **GameLogic.java:** Handles the overall game flow and rules.  
* **Player.java:** Represents the players, managing their titles and scores.  
* **Title.java:** Defines the individual letter titles used in the game.  
* **Dictionary.java:** Validates words against the dictionary.txt file.

## **Diagrams**

* **UML Class Diagram:** Added to the repository.  
* **Sequence Diagrams:** Added to the repository.

## **Test Instructions**

1. Run GameLogic.Java to start the game.  
2. Place titles on the board to form words.  
3. Scores will be calculated based on title values and board bonuses.  
4. Ensure words are valid using the dictionary.txt file.

## **Breakdown of Responsibilities**

* Yahya Al Khateeb: Readme, Dictionary  
* Salim Habbal: Board, GameLogic  
* Aziz Hamad: Player,Title  
* James Tucker: UML class, Sequence Diagrams


# **Milestone 2**

## **File Names**
* **ScrabbleFrame.java:** Manages the main JFrame layout for the GUI.
* **ScrabbleEvent.java:** Handles user interactions and communicates with the game logic (controller).
* **ScrabbleView.java:** Responsible for rendering the UI elements, such as the game board and player scores, on the screen.
* **GameLogic.java:** Manages the game logic, including player turns, tile validation, and board updates.
* **Player.java:** Represents the players, managing their tiles and scores.
* **Title.java:** Defines individual letter tiles used in the game.
* **Board.java:** Represents the board, managing tile placement and game grid.
* **Dictionary.java:** Validates words using the dictionary.

  
## **New Features and Updates**

**GUI Development (View)**

* **Design and Implementation:** The game board layout was created in a JFrame window using ScrabbleFrame.
* **ScrabbleView:** This class is responsible for rendering all the UI elements of the game, including displaying the game board, player scores, and tiles. It communicates with the GameLogic to reflect the real-time state of the game visually.
* **Mouse Interaction:** Mouse events were implemented in ScrabbleView to allow players to place tiles on the board by dragging and clicking. The user can interact with the board through these interactions.
* **Refinement:** Several tests were conducted to ensure smooth interaction, such as preventing tiles from being placed in invalid locations.
* **Design Choices:** The GUI was designed with a simple interface that displays the board, tiles, and player scores. Feedback for valid and invalid moves is provided via dialog boxes.

**Game Controller (Controller)**

* **Player Turns:** The game logic for player turns, including drawing tiles and updating the board, was integrated into the controller (ScrabbleEvent).
* **Model-View Communication:** ScrabbleEvent connects the ScrabbleView (UI) with the GameLogic (model) to update the UI in real time. When the game state changes (e.g., after a valid move), ScrabbleView updates to show the new board and player scores.
* **Move Validation:** The controller provides feedback for invalid moves, such as trying to place tiles in an already occupied spot or submitting an invalid word.
* **End of Game:** The controller also handles end-of-game scenarios, such as determining when the game is over based on the availability of moves.

**Model Unit Testing and Data Validation (Model)**

* **Unit Tests:** Unit tests were created for core game logic, including word placement and scoring.
* **Bug Fixing:** Minor bugs in the word validation logic were fixed, ensuring that words could be correctly placed on the board.
* **Testing Coverage:** All key functions, such as tile validation and score calculation, were thoroughly tested to ensure accuracy.
* **Model Updates:** The UML diagrams were updated to reflect the changes to the model, especially with the introduction of the ScrabbleView and the ScrabbleEvent controller.

**Documentation and UML Updates**

* **Updated UML Diagrams:** The UML class and sequence diagrams were updated to reflect the new ScrabbleFrame, ScrabbleEvent, ScrabbleView, and GameLogic components.
* **README:** The README file was updated to include setup instructions, new features in the game, and a breakdown of tasks.
* **Design Changes:** The data structures were slightly modified to handle player turns, tile placements, and score tracking.

## **Breakdown of Responsibilities**

* Yahya Al Khateeb: GUI Development (View)
* Salim Habbal: Unit tests, Game.java, bug/feedback fixes
* Aziz Hamad: Readme, UML diagrams  
* James Tucker:  Game Controller (Controller)



