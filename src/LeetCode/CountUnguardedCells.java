package LeetCode;

public class CountUnguardedCells {

    static void printMatrix(int[][] mat) {

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }

    }
    static void printMatrix(String[][] mat) {

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }

    }

    public static int countUnguarded(int m, int n, int[][] guards, int[][] walls) {

        String[][] ans = new String[m][n];
        int a=0,b=0;

        for(int i=0;i<guards.length;i++){
            for(int j=0;j<guards[0].length;j=j+2){
                a= guards[i][j];
                b = guards[i][j+1];
                ans[a][b] = "G";

            }
            a++;
            b=0;
        }
        a=0;
        b=0;
        for(int i=0;i<walls.length;i++){
            for(int j=0;j<walls[0].length;j=j+2){
                a = walls[i][j];
                b = walls[i][j+1];
                ans[a][b] = "W";

            }
            a++;
            b=0;
        }
        a=0;
        b=0;
        for(int i =0;i<ans.length;i++){
            for(int j=0;j<ans[0].length;j++){
                if(ans[i][j].equals("G")){
                    while(ans[i][j].equals("W")){
                        ans[i][j] = "X";
                    }
                }
            }
        }
printMatrix(ans);

        return 0;
    }


    public static void main(String[] args) {

        int[][] guards = {{0,0},{1,1},{2,3}};
        int[][] walls = {{0,1},{2,2},{1,4}};
        int m = 4,n= 6;
        int ans; //= 7

//        printMatrix(walls);
        ans= countUnguarded(m,n,guards,walls);
        System.out.println("ans:"+ans);
    }
}
