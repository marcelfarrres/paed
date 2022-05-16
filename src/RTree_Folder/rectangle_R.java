package RTree_Folder;

import java.util.ArrayList;

public class rectangle_R extends figure{
    private final int MAX_NUMBER_OF_ELEMENTS = 3;

    public Point_R min_point;
    public Point_R max_point;

    public ArrayList<figure> descendants;



    public rectangle_R(Point_R same_point){
        min_point = new Point_R(same_point);
        max_point = new Point_R(same_point);

        descendants = new ArrayList<>();

        addDescendant(same_point);
    }

    private void addDescendant(figure point) {
        descendants.add(point);

    }


    public void insertPoint_R(Point_R newPoint_r) {
        if(this.isleaf()){
            addDescendant(newPoint_r);

        }else{
            rectangle_R best = findBestDescendant(newPoint_r);
            best.insertPoint_R(newPoint_r);

        }

        increaseArea(newPoint_r);
        if(checkOverflow()){
            split();
        }

    }



    private void increaseArea(figure f) {
        this.min_point.x_coor = Math.min(f.getMinPoint().x_coor, min_point.x_coor);
        this.min_point.y_coor = Math.min(f.getMinPoint().y_coor, min_point.y_coor);
        this.max_point.x_coor = Math.max(f.getMaxPoint().x_coor, max_point.x_coor);
        this.max_point.y_coor = Math.max(f.getMaxPoint().y_coor, max_point.y_coor);

    }



    private boolean checkOverflow() {
        return descendants.size() > MAX_NUMBER_OF_ELEMENTS;
    }

    private void split() {
        /*
        rectangle_R parent1;
        rectangle_R parent2;
        Point_R[] points = findTheFurthestPoints();
        parent1 = new rectangle_R(points[0]);
        parent2 = new rectangle_R(points[1]);

        ArrayList<Point_R> restOfPoints = getRestOfPoints(points);

        for(Point_R single_point : restOfPoints){
            if(parent1.checkIncrease(single_point) < parent2.checkIncrease(single_point)){
                parent1.addDescendant(single_point);
                parent1.increaseArea(single_point);
            }else{
                parent2.addDescendant(single_point);
                parent2.increaseArea(single_point);

            }
        }




         */
    }

    private rectangle_R findBestDescendant(Point_R point) {
        double minArea = Double.MAX_VALUE;
        rectangle_R minRec = null;
        for(figure fig : descendants){
            rectangle_R r = (rectangle_R) fig;
            double area = r.checkIncrease(point);
            if(area < minArea){
                minRec = r;
                minArea = area;
            }

        }
        return minRec;
    }

    private double checkIncrease(Point_R point) {

        double[] aux_min = new double[2];
        double[] aux_max = new double[2];

        aux_min[0] = Math.min(this.min_point.x_coor, point.x_coor);
        aux_min[1] = Math.min(this.min_point.y_coor,  point.y_coor);
        aux_max[0] = Math.max(this.max_point.x_coor, point.x_coor);
        aux_max[1] = Math.max(this.max_point.y_coor, point.y_coor);

        //returns base * height
        return (aux_max[0] - aux_min[0]) * (aux_max[1] - aux_min[1]);
    }


    private boolean isleaf() {
        //check if its an instance of a class
        return descendants.get(0) instanceof Point_R;

    }

    @Override
    protected Point_R getMinPoint() {
        return this.min_point;
    }

    @Override
    protected Point_R getMaxPoint() {
        return this.max_point;
    }
}
