package RTree_Folder;

import javax.swing.*;
import java.awt.*;

public class graphic_RTree extends JPanel {

    private rectangle_R root;

    public graphic_RTree(rectangle_R root) {

        this.root = root;

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawRTree(root, g);
    }

    private void drawRTree(rectangle_R root, Graphics g) {

        g.drawRect(
                Math.round(root.min_point.x_coor),
                Math.round(root.min_point.y_coor),
                Math.round(root.max_point.x_coor - root.min_point.x_coor),
                Math.round(root.max_point.y_coor - root.min_point.y_coor)
        );

        for(figure single_fig : root.descendants){
            if(single_fig instanceof rectangle_R){
                drawRTree((rectangle_R) single_fig, g);
            }else{
                g.drawOval(
                        Math.round(root.min_point.x_coor) - 2,
                        Math.round(root.min_point.y_coor) - 2,
                        4, 4
                );
            }
        }
    }
}

