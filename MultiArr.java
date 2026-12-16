public class MultiArr {
    public static void main(String[] args){
        int[][] arrMarks = new int[3][3];
        arrMarks[0][0] = 34;
        arrMarks[0][1] = 46;
        arrMarks[0][2] = 74;

        arrMarks[1][0] = 45;
        arrMarks[1][1] = 78;
        arrMarks[1][2] = 79;

        arrMarks[2][0] = 41;
        arrMarks[2][1] = 56;
        arrMarks[2][2] = 29;

        for( int row = 0; row < 3; row++){
            for( int col = 0; col < 3; col++){
                System.out.print(arrMarks[row][col]+" ");
            }
            System.out.println();
        }



    }
}
