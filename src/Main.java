public class Main {
    public static void main(String[] args) throws Exception {

        Board board = new Board(15, 20);
        Snake snake = new Snake(new Position(5, 5));
        Food food = new Food(board, snake);

        Game game = new Game(board, snake, food);
        Renderer renderer = new Renderer();

        try {
            GameLoop gameLoop = new GameLoop(game, renderer);
            gameLoop.start();
        } finally {
            renderer.close();
        }
    }
}