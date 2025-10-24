import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FilenameFilter;
import java.util.*;

public class Main extends JFrame {

    JFrame chooseAssetFrame;
    JLayeredPane layeredPane;

    public static void main(String[] args) {
        new Main();
    }

    Main() {

        super("Chess Crusader"); //creates a Jframe names chess crusader
        setResizable(false);
        getContentPane().setPreferredSize(new Dimension(320, 640));
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        layeredPane = new JLayeredPane();
        layeredPane.setSize(new Dimension(320, 640));
        layeredPane.setOpaque(true);
        layeredPane.setVisible(true);
        add(layeredPane);

        // Fill screen with tiles
        int x = 0;
        int y = 0;
        int width = 80;
        int height = 80;
        int numberOfTiles = 320 * 640 / (width * height); //equals 32
        System.out.println(numberOfTiles);
        for (int i = 0; i < numberOfTiles; i++) {
            System.out.println("[" + (y / 80) + "][" + (x / 80) + "]");
            System.out.println("X: " + x + " | Y: " + y);

            // Add ground tiles
            int row = y / height;
            int col = x / width;
            System.out.println("Row: " + row + " | Col: " + col);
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
                tileLabel.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent evt) {
                        if (evt.getButton() == MouseEvent.BUTTON1)
                            addAsset(finalX, finalY);
                        System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                    }

                });
                layeredPane.add(tileLabel, 0);
            } else if (col == 0) {
                ImageIcon tileImage = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("assets/" + "0" + String.valueOf(9 - row) + "_Chess Crusader.png")));
                tileImage.setImage(tileImage.getImage().getScaledInstance(80, 80, 0));
                JLabel tileLabel = new JLabel(tileImage);
                tileLabel.setBounds(x, y, width, height);
                // Add image to tile by left click
                int finalX = x;
                int finalY = y;
                tileLabel.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent evt) {
                        if (evt.getButton() == MouseEvent.BUTTON1)
                            addAsset(finalX, finalY);
                        System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                    }

                });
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
                tile.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent evt) {
                        if (evt.getButton() == MouseEvent.BUTTON1)
                            addAsset(finalX, finalY);
                        System.out.println("Selected tile x,y: " + finalX + ", " + finalY);
                    }

                });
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

    }

    public void addAsset(int x, int y) {

        if(chooseAssetFrame != null && chooseAssetFrame.isDisplayable()) {
            chooseAssetFrame.dispose();
        }
            chooseAssetFrame = new JFrame("Choose an asset");
            chooseAssetFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            chooseAssetFrame.setResizable(true);
            chooseAssetFrame.setLocationRelativeTo(layeredPane);
            chooseAssetFrame.getContentPane().setPreferredSize(new Dimension(540, 182));
            chooseAssetFrame.pack();
            chooseAssetFrame.setVisible(true);
            JPanel contentPane = new JPanel();
            contentPane.setLayout(new GridLayout(2,8));
            contentPane.setOpaque(true);
            JScrollPane scrollPane = new JScrollPane(contentPane);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            scrollPane.getHorizontalScrollBar().setUnitIncrement(16);
            scrollPane.getVerticalScrollBar().setUnitIncrement(16);


            File assetsFolder = new File(Objects.requireNonNull(getClass().getClassLoader().getResource("assets")).getFile());
            File[] assets = assetsFolder.listFiles(new FilenameFilter() {
                @Override
                public boolean accept(File dir, String name) {
                    return name.endsWith(".jpg") || name.endsWith(".png") || name.endsWith(".jpeg");
                }
            });

            for (int i = 0; i < assets.length; i++) {
                ImageIcon image = new ImageIcon(assets[i].getPath());
                image.setImage(image.getImage().getScaledInstance(80, 80, 0));
                JLabel tile = new JLabel(image);
                tile.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                tile.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (e.getButton() == MouseEvent.BUTTON1) {
                            image.setImage(image.getImage().getScaledInstance(80, 80, 0));
                            JLabel tile = new JLabel(image);
                            tile.setOpaque(true);
                            tile.setBounds(x, y, 80,80);
                            tile.addMouseListener(new MouseAdapter() {
                                @Override
                                public void mousePressed(MouseEvent e) {
                                    // Add image to tile by left click
                                    if (e.getButton() == MouseEvent.BUTTON1) {
                                        addAsset(x, y);
                                        System.out.println("Selected tile x,y: " + x + ", " + y);
                                    }
                                    // remove image from tile by right click
                                    else if (e.getButton() == MouseEvent.BUTTON3) {
                                        layeredPane.remove(tile);
                                        System.out.println("Selected tile x,y: " + x + ", " + y);
                                        layeredPane.repaint();
                                    }
                                }
                            });
                            layeredPane.add(tile, Integer.valueOf(100));
                            layeredPane.repaint();
                            chooseAssetFrame.dispose();
                        }
                    }
                });
                contentPane.add(tile);
                contentPane.repaint();
            }
            chooseAssetFrame.add(scrollPane);
            chooseAssetFrame.repaint();
        }

    public void power_calculation(Object[][] Gametiles){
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

                if (Gametiles[row][col] instanceof Soldier) {
                    if (((Soldier) Gametiles[row][col]).getReligion().equals("muslim")) {

                    } else if (((Soldier) Gametiles[row][col]).getReligion().equals("christian")) {

                    }
                } else if (Gametiles[row][col] instanceof Knight) {

                    if (((Knight) Gametiles[row][col]).getReligion().equals("muslim")) {

                    } else if (((Knight) Gametiles[row][col]).getReligion().equals("christian")) {

                    }
                } else if (Gametiles[row][col] instanceof Catapult) {

                    if (((Catapult) Gametiles[row][col]).getReligion().equals("muslim")) {

                    } else if (((Catapult) Gametiles[row][col]).getReligion().equals("christian")) {

                    }
                } else if (Gametiles[row][col] instanceof Castle) {

                    if (((Castle) Gametiles[row][col]).getReligion().equals("muslim")) {

                    } else if (((Castle) Gametiles[row][col]).getReligion().equals("christian")) {

                    }
                } else if (Gametiles[row][col] instanceof Archer) {

                    if (((Archer) Gametiles[row][col]).getReligion().equals("muslim")) {

                    } else if (((Archer) Gametiles[row][col]).getReligion().equals("christian")) {

                    }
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

}