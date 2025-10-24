import com.sun.jdi.IntegerValue;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Objects;

public class Game implements GameBoard {

    int turn = 1;

    public static JFrame frame;
    JLayeredPane layeredPane;
    ImageIcon muslim_SoldierImage = new ImageIcon("out/production/AP-P4/assets/20_Chess Crusader.png");
    ImageIcon christian_SoldierImage = new ImageIcon("out/production/AP-P4/assets/19_Chess Crusader.png");
    ImageIcon christian_CastleImage = new ImageIcon("out/production/AP-P4/assets/23_Chess Crusader.png");
    ImageIcon muslim_CastleImage = new ImageIcon("out/production/AP-P4/assets/24_Chess Crusader.png");
    ImageIcon muslim_ArcherImage = new ImageIcon("out/production/AP-P4/assets/22_Chess Crusader.png");
    ImageIcon christian_ArcherImage = new ImageIcon("out/production/AP-P4/assets/21_Chess Crusader.png");
    ImageIcon muslim_KnightImage = new ImageIcon("out/production/AP-P4/assets/18_Chess Crusader.png");
    ImageIcon christian_KnightImage = new ImageIcon("out/production/AP-P4/assets/17_Chess Crusader.png");
    ImageIcon muslim_CatapultImage = new ImageIcon("out/production/AP-P4/assets/16_Chess Crusader.png");
    ImageIcon christian_CatapultImage = new ImageIcon("out/production/AP-P4/assets/15_Chess Crusader.png");

    ImageIcon chosen_spot = new ImageIcon("out/production/AP-P4/assets/13_Chess Crusader.png");
    ImageIcon dot = new ImageIcon("out/production/AP-P4/assets/14_Chess Crusader.png");
    ImageIcon power0 = new ImageIcon("out/production/AP-P4/assets/26_Chess Crusader.png");
    ImageIcon power1 = new ImageIcon("out/production/AP-P4/assets/27_Chess Crusader.png");
    ImageIcon power2 = new ImageIcon("out/production/AP-P4/assets/28_Chess Crusader.png");
    ImageIcon power3 = new ImageIcon("out/production/AP-P4/assets/29_Chess Crusader.png");
    ImageIcon power4 = new ImageIcon("out/production/AP-P4/assets/30_Chess Crusader.png");
    ImageIcon power5 = new ImageIcon("out/production/AP-P4/assets/31_Chess Crusader.png");
    ImageIcon power6 = new ImageIcon("out/production/AP-P4/assets/32_Chess Crusader.png");
    ImageIcon power7 = new ImageIcon("out/production/AP-P4/assets/33_Chess Crusader.png");
    ImageIcon power8 = new ImageIcon("out/production/AP-P4/assets/34_Chess Crusader.png");
    ImageIcon power9 = new ImageIcon("out/production/AP-P4/assets/35_Chess Crusader.png");


    public static void main(String[] args) {

        new Game();
    }

    Game() {

        frame = new JFrame("Chess Crusader");
        frame.setResizable(false);
        frame.getContentPane().setPreferredSize(new Dimension(320, 640));
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        layeredPane = new JLayeredPane();
        layeredPane.setSize(new Dimension(320, 640));
        layeredPane.setOpaque(true);
        layeredPane.setVisible(true);
        frame.add(layeredPane);


        Soldier soldier1 = new Soldier(1, 1, 0, 6, muslim_SoldierImage, "muslim");
        Soldier soldier2 = new Soldier(1, 1, 1, 6, muslim_SoldierImage, "muslim");
        Soldier soldier3 = new Soldier(1, 1, 2, 6, muslim_SoldierImage, "muslim");
        Soldier soldier4 = new Soldier(1, 1, 3, 6, muslim_SoldierImage, "muslim");

        Soldier soldier5 = new Soldier(1, 1, 0, 1, christian_SoldierImage, "christian");
        Soldier soldier6 = new Soldier(1, 1, 1, 1, christian_SoldierImage, "christian");
        Soldier soldier7 = new Soldier(1, 1, 2, 1, christian_SoldierImage, "christian");
        Soldier soldier8 = new Soldier(1, 1, 3, 1, christian_SoldierImage, "christian");

        Knight knight1 = new Knight(1, 2, 0, 7, muslim_KnightImage, "muslim");
        Knight knight2 = new Knight(1, 2, 3, 0, christian_KnightImage, "christian");

        Catapult Catapult1 = new Catapult(0, 1, 1, 7, muslim_CatapultImage, "muslim");
        Catapult Catapult2 = new Catapult(0, 1, 2, 0, christian_CatapultImage, "christian");

        Castle Castle1 = new Castle(1, 1, 2, 7, muslim_CastleImage, "muslim");
        Castle Castle2 = new Castle(1, 1, 1, 0, christian_CastleImage, "christian");

        Archer Archer1 = new Archer(2, 1, 3, 7, muslim_ArcherImage, "muslim");
        Archer Archer2 = new Archer(2, 1, 0, 0, christian_ArcherImage, "christian");


        Gametiles[soldier1.getY()][soldier1.getX()] = soldier1;
        Gametiles[soldier2.getY()][soldier2.getX()] = soldier2;
        Gametiles[soldier3.getY()][soldier3.getX()] = soldier3;
        Gametiles[soldier4.getY()][soldier4.getX()] = soldier4;
        Gametiles[soldier5.getY()][soldier5.getX()] = soldier5;
        Gametiles[soldier6.getY()][soldier6.getX()] = soldier6;
        Gametiles[soldier7.getY()][soldier7.getX()] = soldier7;
        Gametiles[soldier8.getY()][soldier8.getX()] = soldier8;

        Gametiles[knight1.getY()][knight1.getX()] = knight1;
        Gametiles[knight2.getY()][knight2.getX()] = knight2;

        Gametiles[Catapult1.getY()][Catapult1.getX()] = Catapult1;
        Gametiles[Catapult2.getY()][Catapult2.getX()] = Catapult2;

        Gametiles[Castle1.getY()][Castle1.getX()] = Castle1;
        Gametiles[Castle2.getY()][Castle2.getX()] = Castle2;

        Gametiles[Archer1.getY()][Archer1.getX()] = Archer1;
        Gametiles[Archer2.getY()][Archer2.getX()] = Archer2;


        //=================================STARTING THE GAME========================================
        music();
        Print_GameBoard(Gametiles);


    }

    // board 32 tile for for ==> gameboard = null ----  ! load picture
    @Override
    public void Print_GameBoard(Piece[][] Gametiles) {
        layeredPane.removeAll();

        // Fill screen with tiles
        int x = 0;
        int y = 0;
        int width = 80;
        int height = 80;
        int numberOfTiles = 320 * 640 / (width * height); //equals 32
        System.out.println(numberOfTiles);
        for (int i = 0; i < numberOfTiles; i++) {
            //System.out.println("[" + (y / 80) + "][" + (x / 80) + "]");
            //System.out.println("X: " + x + " | Y: " + y);

            // Add ground tiles
            int row = y / height;
            int col = x / width;
            //System.out.println("Row: " + row + " | Col: " + col);
            if (row == 7) {

                String assetindex = switch (col) {
                    case 0 -> "02";
                    case 1 -> "10";
                    case 2 -> "11";
                    case 3 -> "12";
                    default -> throw new IllegalStateException("Unexpected value: " + col);
                };
                ImageIcon tileImage = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("assets/" + assetindex + "_Chess Crusader.png")));
                tileImage.setImage(tileImage.getImage().getScaledInstance(80, 80, 0));
                JLabel tileLabel = new JLabel(tileImage);
                tileLabel.setBounds(x, y, width, height);
                // Add image to tile by left click
                int finalX = x;
                int finalY = y;
                 /*
                 tileLabel.addMouseListener(new MouseAdapter() {
                     public void mouseClicked(MouseEvent evt) {
                         if (evt.getButton() == MouseEvent.BUTTON1)
                             //addAsset(finalX, finalY);
                             System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                     }

                 });
                  */
                layeredPane.add(tileLabel, 0);
            } else if (col == 0) {
                ImageIcon tileImage = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("assets/" + "0" + String.valueOf(9 - row) + "_Chess Crusader.png")));
                tileImage.setImage(tileImage.getImage().getScaledInstance(80, 80, 0));
                JLabel tileLabel = new JLabel(tileImage);
                tileLabel.setBounds(x, y, width, height);
                // Add image to tile by left click
                int finalX = x;
                int finalY = y;
                 /*
                 tileLabel.addMouseListener(new MouseAdapter() {
                     public void mouseClicked(MouseEvent evt) {
                         if (evt.getButton() == MouseEvent.BUTTON1)
                             //addAsset(finalX, finalY);
                             System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                     }

                 });
                  */

                layeredPane.add(tileLabel, 0);
            } else {
                String assetindex;
                if ((row % 2 == 0) == (col % 2 == 0)) {
                    assetindex = "01";
                } else {
                    assetindex = "00";
                }
                ImageIcon tileImage = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("assets/" + assetindex + "_Chess Crusader.png")));
                tileImage.setImage(tileImage.getImage().getScaledInstance(80, 80, 0));

                JLabel tile = new JLabel(tileImage);
                tile.setBounds(x, y, width, height);
                // Add image to tile by left click
                int finalX = x;
                int finalY = y;
                 /*
                 tile.addMouseListener(new MouseAdapter() {
                     public void mouseClicked(MouseEvent evt) {
                         if (evt.getButton() == MouseEvent.BUTTON1)
                             //addAsset(finalX, finalY);
                             System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                     }

                 });
                  */
                layeredPane.add(tile, 0);
            }
            layeredPane.repaint(new Rectangle(x, y, width, height));

            x += width;
            if (x >= 320) {
                x = 0;
                y += height;
            }
        }

        layeredPane.repaint();
        SetPieces(Gametiles);
        powerCalculation();

    }

    public void SetPieces(Piece[][] Gametiles) {
        int x = 0;
        int y = 0;
        int width = 80;
        int height = 80;
        int numberOfTiles = 320 * 640 / (width * height); //equals 32

        for (int i = 0; i < numberOfTiles; i++) {
            int row = y / height;
            int col = x / width;

            if (Gametiles[row][col] == null) {
                x += width;
                if (x >= 320) {
                    x = 0;
                    y += height;
                }
                continue;
            } else {
                JLabel pieceLabel = null;
                int layer = 2;

                if (Gametiles[row][col] instanceof Soldier) {
                    if (((Soldier) Gametiles[row][col]).getReligion().equals("muslim")) {
                        pieceLabel = new JLabel(muslim_SoldierImage);
                    } else if (((Soldier) Gametiles[row][col]).getReligion().equals("christian")) {
                        pieceLabel = new JLabel(christian_SoldierImage);
                    }
                } else if (Gametiles[row][col] instanceof Knight) {
                    layer = 3;
                    if (((Knight) Gametiles[row][col]).getReligion().equals("muslim")) {
                        pieceLabel = new JLabel(muslim_KnightImage);
                    } else if (((Knight) Gametiles[row][col]).getReligion().equals("christian")) {
                        pieceLabel = new JLabel(christian_KnightImage);
                    }
                } else if (Gametiles[row][col] instanceof Catapult) {
                    layer = 4;
                    if (((Catapult) Gametiles[row][col]).getReligion().equals("muslim")) {
                        pieceLabel = new JLabel(muslim_CatapultImage);
                    } else if (((Catapult) Gametiles[row][col]).getReligion().equals("christian")) {
                        pieceLabel = new JLabel(christian_CatapultImage);
                    }
                } else if (Gametiles[row][col] instanceof Castle) {
                    layer = 5;
                    if (((Castle) Gametiles[row][col]).getReligion().equals("muslim")) {
                        pieceLabel = new JLabel(muslim_CastleImage);
                    } else if (((Castle) Gametiles[row][col]).getReligion().equals("christian")) {
                        pieceLabel = new JLabel(christian_CastleImage);
                    }
                } else if (Gametiles[row][col] instanceof Archer) {
                    layer = 6;
                    if (((Archer) Gametiles[row][col]).getReligion().equals("muslim")) {
                        pieceLabel = new JLabel(muslim_ArcherImage);
                    } else if (((Archer) Gametiles[row][col]).getReligion().equals("christian")) {
                        pieceLabel = new JLabel(christian_ArcherImage);
                    }
                }

                if (pieceLabel != null) {
                    pieceLabel.setVisible(true);
                    pieceLabel.setBounds(x, y, width, height);
                    pieceLabel.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mousePressed(MouseEvent e) {
                            layeredPane.removeAll();
                            Print_GameBoard(Gametiles);
                            SetPieces(Gametiles);
                            powerCalculation();
                            System.out.println("pressed " + row + " " + col);
                            movePiece(Gametiles[row][col]);
                        }
                    });

                    layeredPane.add(pieceLabel, Integer.valueOf(layer));
                }
            }

            x += width;
            if (x >= 320) {
                x = 0;
                y += height;
            }
        }

        layeredPane.repaint();

    }


    private void powerCalculation() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 4; j++) {
                if (Gametiles[i][j] != null) {
                    Gametiles[i][j].setPower(Gametiles[i][j].getMainPower());
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 4; j++) {
                if (Gametiles[i][j] == null) {
                    continue;
                }

                for (int a = i - 1; a <= i + 1; a++) {
                    for (int b = j - 1; b <= j + 1; b++) {
                        if (a == i && b == j) {
                            continue;
                        }
                        if (a < 0 || a >= 8 || b < 0 || b >= 4) {
                            continue;
                        }
                        if (Gametiles[a][b] == null) {
                            continue;
                        }

                        if (Gametiles[a][b] instanceof Soldier) {
                            if (Gametiles[i][j] instanceof Soldier &&
                                    Gametiles[i][j].getReligion().equals(Gametiles[a][b].getReligion())) {
                                Gametiles[i][j].setPower(Gametiles[i][j].getPower() + 1);
                            }
                        } else if (Gametiles[a][b] instanceof Catapult) {
                            if (!Gametiles[i][j].getReligion().equals(Gametiles[a][b].getReligion())) {
                                Gametiles[i][j].setPower(Gametiles[i][j].getPower() - 2);
                            }
                        } else if (Gametiles[a][b] instanceof Castle) {
                            if (Gametiles[i][j].getReligion().equals(Gametiles[a][b].getReligion())) {
                                Gametiles[i][j].setPower(Gametiles[i][j].getPower() + 1);
                            }
                        }
                    }
                }
            }
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 4; j++) {
                if (Gametiles[i][j] != null) {
                    updateTilePowerIcon(i, j, Gametiles[i][j].getPower());
                }
            }
        }
    }

    private void updateTilePowerIcon(int i, int j, int power) {
        ImageIcon imageIcon;

        switch (power) {
            case 1:
                imageIcon = new ImageIcon(power1.getImage());
                break;
            case 2:
                imageIcon = new ImageIcon(power2.getImage());
                break;
            case 3:
                imageIcon = new ImageIcon(power3.getImage());
                break;
            case 4:
                imageIcon = new ImageIcon(power4.getImage());
                break;
            case 5:
                imageIcon = new ImageIcon(power5.getImage());
                break;
            case 6:
                imageIcon = new ImageIcon(power6.getImage());
                break;
            case 7:
                imageIcon = new ImageIcon(power7.getImage());
                break;
            case 8:
                imageIcon = new ImageIcon(power8.getImage());
                break;
            case 9:
                imageIcon = new ImageIcon(power9.getImage());
                break;
            default:
                imageIcon = new ImageIcon(power0.getImage());
                break;
        }

        imageIcon.setImage(imageIcon.getImage().getScaledInstance(80, 80, 0));
        JLabel tileLabel = new JLabel(imageIcon);
        tileLabel.setVisible(true);
        tileLabel.setBounds(j * 80, i * 80, 80, 80);
        layeredPane.add(tileLabel, Integer.valueOf(40));
        layeredPane.repaint();
    }


    public void movePiece(Piece piece) {
        int x = piece.getX();
        int y = piece.getY();


        if (piece instanceof Soldier) {

            if (piece.getReligion().equals("christian")) {
                if (turn % 2 == 1){
                    for (int i = -1; i < 2; i++) {
                        if (is_move_Valid(x + i, y + 1, "christian")) {

                            JLabel dotLabel = new JLabel();
                            dotLabel.setIcon(dot);
                            dotLabel.setSize(40, 40);
                            dotLabel.setVisible(true);
                            dotLabel.setBounds((x + i) * 80 + 30, (y + 1) * 80 + 20, 40, 40);
                            int finalI = i;
                            dotLabel.addMouseListener(new MouseAdapter() {
                                public void mouseClicked(MouseEvent evt) {
                                    if (evt.getButton() == MouseEvent.BUTTON1) {
                                        if (Gametiles[y + 1][x + finalI] != null) {
                                            if (Gametiles[y + 1][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                Gametiles[y + 1][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + 1);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }
                                        } else if (Gametiles[y + 1][x + finalI] == null) {
                                            Gametiles[y + 1][x + finalI] = piece;
                                            Gametiles[y][x] = null;
                                            piece.setY(piece.getY() + 1);
                                            piece.setX(piece.getX() + finalI);
                                            Print_GameBoard(Gametiles);
                                            SetPieces(Gametiles);
                                            powerCalculation();
                                            layeredPane.remove(dotLabel);
                                            turn++;
                                            sound_effect();

                                        }

                                    }
                                }

                            });

                            layeredPane.add(dotLabel, Integer.valueOf(10));
                        }
                    }

            }
            } else if (piece.getReligion().equals("muslim")) {
                if (turn % 2 == 0) {

                    for (int i = -1; i < 2; i++) {
                        if (is_move_Valid(x + i, y - 1, "muslim")) {

                            JLabel dotLabel = new JLabel();
                            dotLabel.setIcon(dot);
                            dotLabel.setSize(40, 40);
                            dotLabel.setVisible(true);
                            dotLabel.setBounds((x + i) * 80 + 30, (y - 1) * 80 + 20, 40, 40);
                            int finalI = i;
                            dotLabel.addMouseListener(new MouseAdapter() {
                                public void mouseClicked(MouseEvent evt) {
                                    if (evt.getButton() == MouseEvent.BUTTON1) {
                                        if (Gametiles[y - 1][x + finalI] != null) {
                                            if (Gametiles[y - 1][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                Gametiles[y - 1][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() - 1);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }
                                        } else if (Gametiles[y - 1][x + finalI] == null) {
                                            Gametiles[y - 1][x + finalI] = piece;
                                            Gametiles[y][x] = null;
                                            piece.setY(piece.getY() - 1);
                                            piece.setX(piece.getX() + finalI);
                                            Print_GameBoard(Gametiles);
                                            SetPieces(Gametiles);
                                            powerCalculation();
                                            layeredPane.remove(dotLabel);
                                            turn++;
                                            sound_effect();

                                        }

                                    }
                                }

                            });

                            layeredPane.add(dotLabel, Integer.valueOf(10));
                        }
                    }


                }
            }
        } else if (piece instanceof Knight) {
            if (piece.getReligion().equals("christian")) {
                if (turn % 2 == 1) {

                    for (int i = -2; i < 3; i++) {
                        for (int j = -2; j < 3; j++) {

                            if ((i == -2 && j == -1) || (i == -2 && j == 1) || (i == -1 && j == -2) || (i == -1 && j == 2) || (i == 0 && j == 0) || (i == 1 && j == -2) || (i == 1 && j == 2) || (i == 2 && j == -1) || (i == 2 && j == 1)) {
                                continue;
                            }

                            if (is_move_Valid(x + i, y + j, "christian")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] != null) {
                                                if (Gametiles[y + finalJ][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                    Gametiles[y + finalJ][x + finalI] = piece;
                                                    Gametiles[y][x] = null;
                                                    piece.setY(piece.getY() + finalJ);
                                                    piece.setX(piece.getX() + finalI);
                                                    Print_GameBoard(Gametiles);
                                                    SetPieces(Gametiles);
                                                    powerCalculation();
                                                    layeredPane.remove(dotLabel);
                                                    turn++;
                                                    sound_effect();

                                                }
                                            } else if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

                }
            } else if (piece.getReligion().equals("muslim")) {
                if (turn % 2 == 0) {

                    for (int i = -2; i < 3; i++) {
                        for (int j = -2; j < 3; j++) {

                            if ((i == -2 && j == -1) || (i == -2 && j == 1) || (i == -1 && j == -2) || (i == -1 && j == 2) || (i == 0 && j == 0) || (i == 1 && j == -2) || (i == 1 && j == 2) || (i == 2 && j == -1) || (i == 2 && j == 1)) {
                                continue;
                            }

                            if (is_move_Valid(x + i, y + j, "muslim")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] != null) {
                                                if (Gametiles[y + finalJ][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                    Gametiles[y + finalJ][x + finalI] = piece;
                                                    Gametiles[y][x] = null;
                                                    piece.setY(piece.getY() + finalJ);
                                                    piece.setX(piece.getX() + finalI);
                                                    Print_GameBoard(Gametiles);
                                                    SetPieces(Gametiles);
                                                    powerCalculation();
                                                    layeredPane.remove(dotLabel);
                                                    turn++;
                                                    sound_effect();

                                                }
                                            } else if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

                }
            }
        } else if (piece instanceof Castle) {
            if (piece.getReligion().equals("christian")) {
                if (turn % 2 == 1) {

                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {


                            if (is_move_Valid(x + i, y + j, "christian")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

                }
            } else if (piece.getReligion().equals("muslim")) {
                if (turn % 2 == 0) {

                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {


                            if (is_move_Valid(x + i, y + j, "muslim")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

                }
            }
        } else { //any Piece other than knight and soldier

            if (piece.getReligion().equals("christian")) {
                if (turn % 2 == 1) {

                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {

                            if (is_move_Valid(x + i, y + j, "christian")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] != null) {
                                                if (Gametiles[y + finalJ][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                    Gametiles[y + finalJ][x + finalI] = piece;
                                                    Gametiles[y][x] = null;
                                                    piece.setY(piece.getY() + finalJ);
                                                    piece.setX(piece.getX() + finalI);
                                                    Print_GameBoard(Gametiles);
                                                    SetPieces(Gametiles);
                                                    powerCalculation();
                                                    layeredPane.remove(dotLabel);
                                                    turn++;
                                                    sound_effect();

                                                }
                                            } else if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

                }
            } else if (piece.getReligion().equals("muslim")) {
                if (turn % 2 == 0){

                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {

                            if (is_move_Valid(x + i, y + j, "muslim")) {

                                JLabel dotLabel = new JLabel();
                                dotLabel.setIcon(dot);
                                dotLabel.setSize(40, 40);
                                dotLabel.setVisible(true);
                                dotLabel.setBounds((x + i) * 80 + 30, (y + j) * 80 + 20, 40, 40);
                                int finalJ = j;
                                int finalI = i;
                                dotLabel.addMouseListener(new MouseAdapter() {
                                    public void mouseClicked(MouseEvent evt) {
                                        if (evt.getButton() == MouseEvent.BUTTON1) {
                                            if (Gametiles[y + finalJ][x + finalI] != null) {
                                                if (Gametiles[y + finalJ][x + finalI].getPower() <= Gametiles[y][x].getPower()) {
                                                    Gametiles[y + finalJ][x + finalI] = piece;
                                                    Gametiles[y][x] = null;
                                                    piece.setY(piece.getY() + finalJ);
                                                    piece.setX(piece.getX() + finalI);
                                                    Print_GameBoard(Gametiles);
                                                    SetPieces(Gametiles);
                                                    powerCalculation();
                                                    layeredPane.remove(dotLabel);
                                                    turn++;
                                                    sound_effect();

                                                }
                                            } else if (Gametiles[y + finalJ][x + finalI] == null) {
                                                Gametiles[y + finalJ][x + finalI] = piece;
                                                Gametiles[y][x] = null;
                                                piece.setY(piece.getY() + finalJ);
                                                piece.setX(piece.getX() + finalI);
                                                Print_GameBoard(Gametiles);
                                                SetPieces(Gametiles);
                                                powerCalculation();
                                                layeredPane.remove(dotLabel);
                                                turn++;
                                                sound_effect();

                                            }

                                        }
                                    }

                                });

                                layeredPane.add(dotLabel, Integer.valueOf(10));
                            }

                        }

                    }

            }
            }

        }
        isGameFinished();
    }

    public boolean is_move_Valid(int x, int y, String religion) {
        if (isOutOfBound(x, y)) {
            return false;
        }
        if (Gametiles[y][x] != null) {
            if (Gametiles[y][x].getReligion().equals(religion)) {
                return false;
            }
        }
        return true;
    }

    public boolean isOutOfBound(int x, int y) {
        if (y > 7 || y < 0 || x > 3 || x < 0) {
            return true;
        }
        return false;
    }

    public void isGameFinished() {
        boolean is_muslim_castle_alive = false;
        boolean is_christian_castle_alive = false;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 4; j++) {
                if(Gametiles[i][j] == null || Gametiles[i][j].equals(null)){
                    continue;
                }
                if (Gametiles[i][j].getClass().getSimpleName().equals("Castle")) {
                    if (Gametiles[i][j].getReligion().equals("muslim")) {
                        is_muslim_castle_alive = true;
                    } else {
                        is_christian_castle_alive = true;
                    }
                }
            }
        }
        if (is_muslim_castle_alive && !is_christian_castle_alive) {
            JOptionPane.showMessageDialog(null, "muslim won", "yay", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        } else if (!is_muslim_castle_alive && is_christian_castle_alive) {
            JOptionPane.showMessageDialog(null, "christian won", "yay", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }
    public void music() { // "C:\Users\Novin-Pc\Desktop\Aria Math - C418.wav"
        try {
            File soundFile = new File("C:/Users/Novin-Pc/Desktop/Aria Math - C418.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);

            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
            clip.loop(5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sound_effect() { // "C:/Users/Novin-Pc/Desktop/Song1.wav"
        try {
            File soundFile = new File("C:/Users/Novin-Pc/Desktop/Song1.wav");
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);

            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}


