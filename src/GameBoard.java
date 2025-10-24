import javax.swing.*;
import java.util.Objects;

public interface GameBoard {

    Piece[][] Gametiles = new Piece[8][4];

     void Print_GameBoard(Piece[][] Gametiles);

     void SetPieces(Piece[][] Gametiles);




}
