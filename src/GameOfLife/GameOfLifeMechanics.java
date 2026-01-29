package GameOfLife;

public class GameOfLifeMechanics implements CellEvents {
    static final int ROWS = 20;
    static final int COLS = 50;

    static final char ALIVE = 'X';
    static final char DEAD  = ' ';

    private Cell[][] nextGrid = new Cell[ROWS][COLS];

    private boolean gridHasChanged = false;

    public void main(String[] args) throws Exception {
        Cell[][] grid = seedFromText(); // controlled seed

        // ANSI: clear once, hide cursor
        System.out.print("\u001B[2J");     // clear screen
        System.out.print("\u001B[?25l");   // hide cursor
        System.out.flush();

        // Ensure cursor is restored even if you stop the program
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.print("\u001B[?25h"); // show cursor
            System.out.print("\u001B[0m");   // reset formatting
            System.out.flush();
        }));

        int round = 0;
        gridHasChanged = true;

        while (gridHasChanged) {
            System.out.print("\u001B[H"); // cursor to top-left (home)
            System.out.flush();

            printFrame(grid, round);

            gridHasChanged= false;
            generateNextGrid(grid);

            // swap (si on ne crée pas un nouveau tableau, on ne fait qu'assigner le même tableau a deux variable ie: grid = nextGrid)
            Cell[][] tmp = grid; //cré un nouveau tableau..
            grid = nextGrid;
            nextGrid = tmp;

            round++;

            Thread.sleep(150);
        }

        System.out.println("\n\n\n\nLIFE HAS STABILIZED");

    }

    // ---- Display ----
    void printFrame(Cell[][] grid, int round) {
        StringBuilder sb = new StringBuilder();

        sb.append("Game of Life - Round ").append(round).append('\n');

        sb.append(border()).append('\n');

        for (int r = 0; r < ROWS; r++) {
            sb.append(String.format("%02d",r)+"|");
            for (int c = 0; c < COLS; c++) {
                sb.append(grid[r][c].toString());
            }
            sb.append('|').append('\n');
        }

        sb.append(border()).append('\n');
        sb.append("Ctrl+C to stop.\n");

        System.out.print(sb.toString());
    }

    String border() {
        StringBuilder b = new StringBuilder();
        b.append("+++");
        for (int i = 0; i < COLS; i++) {
            b.append(i % 10);
        }
        b.append('+');
        return b.toString();
    }

    // ---- Life rules ----
    Cell[][] generateNextGrid(Cell[][] grid) {

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int neighborCount = countNeighbors(grid, r, c);
                var currentCell = grid[r][c];
                currentCell.evaluateYourLife(neighborCount, this);
            }
        }

        return nextGrid;
    }

    int countNeighbors(Cell[][] grid, int r, int c) {
        int rows = grid.length;
        int cols = grid[0].length;

        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;

                int rr = r + dr;
                int cc = c + dc;

                if (rr >= 0 && rr < rows && cc >= 0 && cc < cols) {
                    if (grid[rr][cc].isAlive()) count++;
                }
            }
        }
        return count;
    }

    // ---- Controlled seed (exactly 20 lines of 50 chars) ----
    Cell[][] seedFromText() {
        String[] seed = {
                "..................................................",
                "..................................................",
                "....#.............................................",
                ".....#............................................",
                "...###............................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                "..................................................",
                ".................................................."
        };

        Cell[][] grid = new Cell[ROWS][COLS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c] = seed[r].charAt(c) == '#' ? new LivingCell(r,c):new DeadCell(r,c);
            }
        }
        return grid;
    }

    @Override
    public void iSurvived(Cell cell) {
        nextGrid[cell.x][cell.y] = cell;
    }

    @Override
    public void iNowAmUndead(Cell cell) {
        nextGrid[cell.x][cell.y] = new LivingCell(cell);
        gridHasChanged= true;
    }

    @Override
    public void iAmStillDead(Cell cell) {
        nextGrid[cell.x][cell.y] = cell;
    }

    @Override
    public void iDied(Cell cell) {
        nextGrid[cell.x][cell.y] = new DeadCell(cell);
        gridHasChanged= true;
    }
}
