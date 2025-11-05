

# **Milestone 3**

## **File Names**
* **ScrabbleFrame.java:** manages the main JFrame layout for the GUI, with added support for resetting the game, displaying special tiles, and enabling tile swapping.
* **ScrabbleEvent.java:** handles user interactions, communicates with the game logic, and integrates additional actions like tile swapping, AI moves, and game resets.
* **ScrabbleView.java:** is responsible for rendering the UI elements such as the game board, player scores, and special tiles, highlighting valid and invalid moves, updating real-time scores, and providing a visual reset option.
* **GameLogic.java:** manages the game logic, including player turns, tile validation, special tile scoring, AI moves, and board updates, while also tracking the game state to handle end-of-game conditions. 
* **Player.java:** represents the players, managing their tiles, scores, tile swapping, and AI-specific behaviors.
* **AIOpponent.java:** extends the game logic by implementing an AI player, which evaluates possible moves and selects the optimal word based on the current board state and the player's tiles.
* **Title.java:** defines individual letter tiles used in the game, supporting special scoring tiles such as double and triple letter/word scores.
* **Board.java:** represents the board, managing tile placement, special tiles, and game grid reset functionality.
* **Dictionary.java:** validates words using the dictionary and provides word suggestions for AI players.

  
## **New Features and Updates**

**GUI Development (View)**

* **Design and Implementation:** The game board layout in ScrabbleFrame was updated to support special tiles, including double and triple letter/word scores, which are visually distinct.
* **ScrabbleView Enhancements:** Real-time score rendering and visual updates for the board were added, along with drag-and-drop functionality for tiles. Tile placements are now dynamically validated, with valid and invalid moves highlighted, and end-of-game summaries are displayed with final scores and the winner.
* **Reset Button:** A reset button was added to allow players to restart the game without closing the application.
* **Feedback and Summaries:** Dialog boxes were added to provide feedback for invalid moves and to display end-of-game summaries.


**Game Controller (Controller)**

* **Tile Swapping:** Implemented logic for players to exchange tiles with the bag.
* **AI Integration:** Added AIOpponent class to represent AI players, who evaluate possible moves based on their tiles and the dictionary. The AI selects the optimal word to play using AIMove and filters moves dynamically.
* **Game Reset and Restart:** Functionality was added to reset the game state, including resetting the board, scores, and player hands.
* **Player Turn Logic:** Player turn handling was enhanced to account for tile swaps, AI moves, and end-of-game conditions.
* **End of Game Handling:** Logic was added to detect when the game ends, such as when no valid moves remain or all tiles are used. End-of-game dialogs summarizing the results were implemented.

  
**AI Player (AIOpponent)**

* **Dictionary Integration:** The AIOpponent class uses the dictionary to evaluate possible valid words based on the player's tiles.
* **Optimal Word Selection:** The AI filters the dictionary to exclude words that require letters not in the player's tiles. It sorts possible words based on their length and attempts to play the highest-value word.
* **Dynamic Evaluation:** The AI dynamically evaluates possible moves after filtering invalid words.
* **Testing:** The AI logic was tested using sample tile hands and dictionary files to ensure it consistently selects optimal moves.
  
  
**Model Unit Testing and Data Validation (Model)**

* **Unit Tests:** Added tests for tile swapping functionality, AI move generation and execution, scoring calculations for special tiles, and reset and restart mechanics.
* **Bug Fixing:** Fixed issues with adjacency validation and scoring to ensure correct handling of complex word placements.
* **Testing Coverage:** Extended testing for all new features, including real-time score updates, special tile scoring, and game-ending logic.
* **Model Updates:** The UML diagrams were updated to reflect the changes to the model, especially with the introduction of the AI integration.

**Documentation and UML Updates**

* **Updated UML Diagrams:** The UML diagrams now include the new AIOpponent class and its integration with the Player, Dictionary, and Board components.
* **README:** The README file was expanded to highlight these new features and describe enhanced gameplay mechanics.
* **Design Changes:** Data structures were updated to handle special tile scoring and reset functionality, and player and board interactions were refined for smoother integration of the new features.
  
## **Breakdown of Responsibilities**

* Yahya Al Khateeb: Readme, UML diagrams 
* Salim Habbal: Testing, Bug Fixes
* Aziz Hamad: Blank Tiles, Premium Squares
* James Tucker: AI Player Implementation



