package GameOfLife;

public class LivingCell extends Cell {

    public LivingCell(int x, int y) {
        super(x, y);
    }

    public LivingCell(Cell mycell) {
        super(mycell);
    }

    @Override
    public boolean isAlive() {return true;}

    @Override
    public String toString() {
        return "X";
    }

    @Override
    public void evaluateYourLife(int neighborCount, CellEvents world) {

        if (neighborCount == 2 || neighborCount == 3)
        {
            world.iSurvived(this);
        }
        else
        {
            world.iDied(this);
        }
    }
}
