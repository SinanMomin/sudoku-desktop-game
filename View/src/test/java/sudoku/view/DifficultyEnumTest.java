package sudoku.view;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

class DifficultyEnumTest {

    // counts how many cells are empty (value 0)
    private int countEmpty(SudokuBoard board) {
        int count = 0;
        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                if (board.getField(x, y).getValue() == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    @Test
    void easyRemovesThirtyFields() throws Exception {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);
        assertEquals(30, countEmpty(board));
    }

    @Test
    void hardRemovesSeventyFields() throws Exception {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        DifficultyEnum.HARD.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);
        assertEquals(70, countEmpty(board));
    }
}