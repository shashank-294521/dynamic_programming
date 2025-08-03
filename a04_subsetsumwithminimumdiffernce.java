import java.util.ArrayList;
import java.util.List;

public class a04_subsetsumwithminimumdiffernce {

    public static List<Integer>  subsetSumWithMinDiff(int[] arr, int sum,int n) {
        boolean[][] t=new boolean[n+1][sum+1];
        for(int i=0;i<n+1;i++){
            t[i][0]=true;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(arr[i-1]<=j){
                    t[i][j]=t[i-1][j-arr[i-1]]||t[i-1][j];
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<=sum/2;i++){
            if(t[n][i]){
                list.add(i);
            }
        }
        return list;
    }
    public static void main(String[] args) {
        int[] arr ={2,-1,0,4,-2,-9};
        int sum=0;
       for(int i=0;i<arr.length;i++){
        sum=sum+arr[i];
       }
      List<Integer> list=subsetSumWithMinDiff(arr, sum, arr.length);
      System.out.println(list); 

      int min=Integer.MAX_VALUE;
      for(int i=0;i<list.size();i++){
        min=Math.min(min,sum-2*list.get(i));
      }
      System.out.println(min);

    }
}
