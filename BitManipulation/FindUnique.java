public class FindUnique {
    public static void main(String args[]){
        int arr[]= {1,2,3,4,5,1,2,3,4};
        System.out.println(isUnique( arr));
    }
    private static int isUnique(int arr[]){
        int unique =0;
       for( int i=0;i<arr.length;i++)
        unique= arr[i]^unique;
        return unique;
}
        

    }
