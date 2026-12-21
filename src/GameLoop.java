import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class GameLoop {

    private Game game;
    private final Renderer renderer;
    private long lastTime;
    private final long tickInterval = 130_000_000L;

    private boolean running = true;

    public GameLoop(Game game, Renderer renderer) {
        this.game = game;
        this.renderer = renderer;
    }

    public void start() throws IOException, InterruptedException {
        renderer.render(game);

        lastTime = System.nanoTime();

        while (running) {
            handleInput();

            if (!running) {
                break;
            }

            long currentTime = System.nanoTime();
            long elapsed = currentTime - lastTime;

            if (elapsed >= tickInterval) {
                game.update();
                renderer.render(game);

                lastTime = currentTime;
            }

            Thread.sleep(3);
        }
    }

    private void handleInput() throws IOException {
        KeyStroke key;

        while ((key = renderer.pollInput()) != null) {

            switch (key.getKeyType()) {
                case ArrowUp -> game.setDirection(Direction.UP);
                case ArrowDown -> game.setDirection(Direction.DOWN);
                case ArrowLeft -> game.setDirection(Direction.LEFT);
                case ArrowRight -> game.setDirection(Direction.RIGHT);

                case Escape, EOF -> {
                    running = false;
                    return;
                }

                case Character -> {
                    switch (Character.toLowerCase(key.getCharacter())) {
                        case 'w' -> game.setDirection(Direction.UP);
                        case 's' -> game.setDirection(Direction.DOWN);
                        case 'a' -> game.setDirection(Direction.LEFT);
                        case 'd' -> game.setDirection(Direction.RIGHT);

                        case 'p' -> {
                            if (game.getGameState() == Game.GameState.RUNNING) {
                                game.pauseGame();
                            } else if (game.getGameState() == Game.GameState.PAUSED) {
                                game.resumeGame();
                            }

                            renderer.render(game);
                        }
                        case 'r' -> {
                            if (game.getGameState() == Game.GameState.GAME_OVER ||
                                    game.getGameState() == Game.GameState.WON) {

                                restartGame();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private void restartGame() throws IOException {
        Board board = game.getBoard();
        Position start = new Position(board.getWidth() / 2, board.getHeight() / 2);
        Snake snake = new Snake(start);
        Food food = new Food(board, snake);

        game = new Game(board, snake, food);

        renderer.render(game);
        lastTime = System.nanoTime();
    }
}