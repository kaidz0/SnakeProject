public class Board {
    final private int height;
    final private int width;


    public Board(int height, int width){
        if (height < 5 || width < 5){
            throw new IllegalArgumentException("height and weight must be >= 5");
        }

        this.height = height;
        this.width = width;
    }


    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
    public boolean positionInBoard(Position position){
        return 0 <= position.getX() && position.getX() < width && 0 <= position.getY() && position.getY() < height;
    }
}
