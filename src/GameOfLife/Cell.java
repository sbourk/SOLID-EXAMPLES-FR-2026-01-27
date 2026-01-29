package GameOfLife;

public abstract class Cell {
    public int x;
    public int y;

    public boolean isAlive() {return false;}

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Cell(Cell mycell) {
        this.x = mycell.x;
        this.y = mycell.y;
    }

    public abstract void evaluateYourLife(int neighborCount, CellEvents world);
}

