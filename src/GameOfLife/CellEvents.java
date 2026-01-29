package GameOfLife;

public interface CellEvents
{
    void iSurvived(Cell cell);
    void iDied(Cell cell);
    void iNowAmUndead(Cell cell);
    void iAmStillDead(Cell cell);
}
