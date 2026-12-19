import java.util.Random;

public class Food implements FoodObserver{
    private Board board;
    private Snake snake;
    private final Random random = new Random();
    private Position lastPosition = null;
    private int square;


    public Food(Board board, Snake snake){
        this.board = board;
        this.snake = snake;
        this.square = board.getHeight() * board.getWidth();
    }


    @Override
    public void onFoodEaten() {
        generateNewPosFood();
    }

    public Position generateNewPosFood(){
        if (snake.getSizeOfSnake() >= square) {
            lastPosition = null;
            return null;
        }
        //ТУТ ГДЕ-ТО ЛОГИКА ПРОВЕРКИ ЧТО ЛАСТ ЕДУ СЪЕЛИ :) но без флага тут не обойтись наверное на данный момент, так что потом надо будет сделать #TODO
        //КАК ВАРИАНТ МОЖНО РЕАЛИЗОВАТЬ ПАТТЕРН ОБСЕРВЕР ЧТОБЫ ЕДА САМА УЗНАВАЛА
        Position currentPosition;
        do {
            int x = random.nextInt(board.getWidth()); //ПЕРВОЕ ЛОГИЧНОЕ ПРИМЕНЕНИЕ ДУ ВАЙЛ ЛУПА    )))))))
            int y = random.nextInt(board.getHeight());
            currentPosition  = new Position(x, y);
        } while (snake.checkPosition(currentPosition));
        lastPosition = currentPosition;
        return currentPosition;



    }

    public Position getLastPosition() {
        return lastPosition;
    }
}
