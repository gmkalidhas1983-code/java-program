
public class ArrayDivision{
    public static void main(String[] args){
        int[][] a = {
            {4, 5},
            {6 ,7}
        };
        int[][] b ={
            {5, 2},
            {8, 9}
        };
        int[][]c=new int[2][2];
        int i,j;
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
            c[i][j] = a[i][j]/b[i][j];
            }
        }
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
            System.out.print (c[i][j]+" ");
            }
            System.out.println(" ");
            


    }
  }
}
