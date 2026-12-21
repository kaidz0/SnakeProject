import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

import java.io.IOException;
import java.util.Collection;
import java.util.Random;

public class Renderer {

    private final Screen screen;
    private final TextGraphics graphics;

    private final int offsetX = 2;
    private final int offsetY = 3;

    public Renderer() throws IOException {
        screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();
        screen.setCursorPosition(null);

        graphics = screen.newTextGraphics();
    }

    public void render(Game game) throws IOException {
        screen.clear();

        drawBoard(game.getBoard());
        drawSnake(game.getSnake());
        drawFood(game.getFood());
        drawScore(game.getScore());
        drawGameState(game.getGameState());
        drawControls(game.getBoard());

        screen.refresh();
    }

    private int getScreenX(int x){
        return x + offsetX;
    }
    private int getScreenY(int y){
        return y + offsetY;
    }

    private void drawBoard(Board board) {
        TerminalPosition leftTopCorner = new TerminalPosition(offsetX - 1, offsetY - 1);
        TerminalPosition rightTopCorner = new TerminalPosition(offsetX + board.getWidth(), offsetY - 1);
        TerminalPosition leftDownCorner = new TerminalPosition(offsetX - 1, offsetY + board.getHeight());
        TerminalPosition rightDownCorner = new TerminalPosition(offsetX + board.getWidth(), offsetY + board.getHeight());

        Random random = new Random();
        TextColor.ANSI[] textColors = {TextColor.ANSI.WHITE, TextColor.ANSI.CYAN_BRIGHT};

        graphics.setForegroundColor(textColors[random.nextInt(2)]);
        graphics.drawLine(leftTopCorner, rightTopCorner, '#');
        graphics.drawLine(leftTopCorner, leftDownCorner, '#');
        graphics.drawLine(rightTopCorner, rightDownCorner, '#');
        graphics.drawLine(leftDownCorner, rightDownCorner, '#');
    }

    private void drawSnake(Snake snake) {
        Collection<Position> positionsSnake = snake.getAllPositionsInDeque();
        graphics.setForegroundColor(TextColor.ANSI.RED);
        for (Position position : positionsSnake){
            graphics.setCharacter(getScreenX(position.getX()), getScreenY(position.getY()), 'O');
        }
        graphics.setForegroundColor(TextColor.ANSI.BLUE);
        graphics.setCharacter(getScreenX(snake.getHead().getX()), getScreenY(snake.getHead().getY()), '@');

    }

    private void drawFood(Food food) {
        Position foodPosition = food.getLastPosition();
        if (foodPosition == null){
            return;
        }
        graphics.setForegroundColor(TextColor.ANSI.YELLOW);
        graphics.setCharacter(getScreenX(foodPosition.getX()), getScreenY(foodPosition.getY()), '*');

    }

    private void drawScore(int score) {
        graphics.putString(0, 0, String.format("SCORE: %d", score));

    }

    private void drawGameState(Game.GameState state) {
        graphics.putString(0, 1, String.format("GAME STATE: %s", state));


    }

    private void drawControls(Board board) {
        graphics.setForegroundColor(TextColor.ANSI.BLUE);
        graphics.putString(offsetX - 1, offsetY + board.getHeight() + 1, "WASD / ARROWS - Move");
        graphics.putString(offsetX - 1, offsetY + board.getHeight() + 2, "P - Pause");
        graphics.putString(offsetX - 1, offsetY + board.getHeight() + 3, "ESC - Exit");
    }

    public void close() throws IOException {
        screen.close();
    }

    public KeyStroke pollInput() throws IOException {
        return screen.pollInput();
    }
}