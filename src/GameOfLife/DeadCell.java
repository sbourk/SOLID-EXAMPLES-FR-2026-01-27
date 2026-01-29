package GameOfLife;

public class DeadCell extends Cell {

    public DeadCell(int x, int y) {
        super(x, y);
    }

    public DeadCell(Cell cell) {
        super(cell);
    }

    @Override
    public String toString() {
        return " ";
    }

    @Override
    public void evaluateYourLife(int neighborCount, CellEvents world) {
        if (neighborCount == 3)
            world.iNowAmUndead(new LivingCell(this.x,this.y));
        else
            world.iAmStillDead(this);
    }
}
