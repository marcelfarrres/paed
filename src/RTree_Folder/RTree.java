package RTree_Folder;

public class RTree {

    private rectangle_R superiorRectangle;


    public void insertPoint_R(Point_R newPoint_R){
        if(superiorRectangle == null){
            superiorRectangle = new rectangle_R(newPoint_R);

        }else{
            superiorRectangle.insertPoint_R(newPoint_R);


        }

    }



}
