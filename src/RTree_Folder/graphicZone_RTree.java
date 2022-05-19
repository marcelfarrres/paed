package RTree_Folder;

import javax.swing.*;
import java.awt.*;

public class graphicZone_RTree extends JPanel {

    private rectangle_R root;
    private int SIZE;
    private float X_mult;
    private float Y_mult;
    private float minX;
    private float minY;
    private float maxX;
    private float maxY;

    public graphicZone_RTree(rectangle_R root, int SIZE, float minX_, float minY_, float maxX_, float maxY_) {

        this.SIZE = SIZE;
        this.root = root;

        X_mult = SIZE / (maxX_ - minX_);
        Y_mult = SIZE / (maxY_ - minY_);
        //X_mult = 1;
        //Y_mult = 1;

        minX = minX_;
        minY = minY_;
        maxX = maxX_;
        maxY = maxY_;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawRTree(root, g);
    }

    private float getmax_X(){
        return this.root.max_point.x_coor;
    }

    private float getmax_Y(){
        return this.root.max_point.y_coor;
    }



    private void drawRTree(rectangle_R root, Graphics g) {

        if(root.min_point.x_coor > minX && root.min_point.y_coor > minY && root.max_point.x_coor < maxX && root.max_point.y_coor < maxY) {
            g.drawRect(
                    Math.round(root.min_point.x_coor * X_mult),
                    Math.round(root.min_point.y_coor * Y_mult),
                    Math.round((root.max_point.x_coor - root.min_point.x_coor) * X_mult),
                    Math.round((root.max_point.y_coor - root.min_point.y_coor) * Y_mult)
            );
        }

        for(figure single_fig : root.descendants){
            if(single_fig instanceof rectangle_R){
                drawRTree((rectangle_R) single_fig, g);
            }else{
                if(root.min_point.x_coor > minX && root.min_point.y_coor > minY && root.max_point.x_coor < maxX && root.max_point.y_coor < maxY) {
                    g.drawOval(
                            Math.round(root.min_point.x_coor * X_mult) - 2,
                            Math.round(root.min_point.y_coor * Y_mult) - 2,
                            4, 4
                    );
                }
            }
        }
    }
}

