public class Game {
    private final Board board;
    private final Snake snake;
    private final Food food;
    private int score = 0;
    private GameState gameState = GameState.RUNNING;
    private Direction requestedDirection;
    private final FoodManager foodManager = new FoodManager();

    public enum GameState {
        RUNNING, PAUSED, GAME_OVER, WON
    }

    public Game(Board board, Snake snake, Food food) {
        this.board = board;
        this.snake = snake;
        this.food = food;
        this.requestedDirection = snake.getCurrentDirection();

        foodManager.subscribe(food);
        food.generateNewPosFood();

        if (isBoardFull()) {
            gameState = GameState.WON;
        }
    }

    public void update() {
        if (gameState != GameState.RUNNING) {
            return;
        }

        Position requestedPosition =
                snake.getHead().goToDirection(requestedDirection);

        boolean pointFlag =
                requestedPosition.equals(food.getLastPosition());

        boolean outsideBoard =
                !board.positionInBoard(requestedPosition);

        boolean hitsBody =
                snake.checkPosition(requestedPosition);

        boolean movingIntoTail =
                requestedPosition.equals(snake.getTail()) && !pointFlag;

        if (outsideBoard || (hitsBody && !movingIntoTail)) {
            gameState = GameState.GAME_OVER;
            return;
        }

        snake.move(requestedDirection, pointFlag);

        if (pointFlag) {
            score++;
            foodManager.notifyFoodEaten();

            if (isBoardFull()) {
                gameState = GameState.WON;
            }
        }
    }

    private boolean isBoardFull() {
        return snake.getSizeOfSnake() ==
                board.getWidth() * board.getHeight();
    }

    public void setDirection(Direction direction) {
        if (direction == null ||
                snake.getCurrentDirection().isOpposite(direction)) {
            return;
        }

        requestedDirection = direction;
    }

    public void resumeGame() {
        if (gameState == GameState.PAUSED) {
            gameState = GameState.RUNNING;
        }
    }

    public void pauseGame() {
        if (gameState == GameState.RUNNING) {
            gameState = GameState.PAUSED;
        }
    }

    public int getScore() {
        return score;
    }

    public GameState getGameState() {
        return gameState;
    }

    public Snake getSnake() {
        return snake;
    }

    public Food getFood() {
        return food;
    }

    public Board getBoard() {
        return board;
    }
}