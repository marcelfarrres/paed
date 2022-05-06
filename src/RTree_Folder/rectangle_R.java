package RTree_Folder;

import java.util.ArrayList;

public class rectangle_R extends figure{
    public Point_R min_point;
    public Point_R max_point;

    public ArrayList<figure> descendants;

    public rectangle_R(Point_R min_point, Point_R max_point) {
        this.min_point = min_point;
        this.max_point = max_point;
        this.descendants = new ArrayList<>();
    }
}
