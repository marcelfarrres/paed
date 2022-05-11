package RTree_Folder;

public class RTree {
    private final int MAX_NUMBER_OF_ELEMENTS = 3;

    private rectangle_R superiorRectangle;

    Point_R Adam;
    Point_R Eva;
    //necesitamos analizar dos puntos primero de usar el constructor ya hay que comenzar con un rectangulo baaaasico
    public RTree(Point_R point1, Point_R point2) {
        this.superiorRectangle new rectangle_R(point1, point2);
    }
}
