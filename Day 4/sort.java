import java.util.Arrays;
public class sort{
    public static void main(String[] args){
        int arr1[]={3,7,2,9,1};
        int arr2[]={23,12,65,11,24};
        int n=arr1.length+arr2.length;
        int a[]=new int[n];
        for(int i=0;i<arr1.length;i++){
            a[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            a[i+arr1.length]=arr2[i];
        }
        Arrays.sort(a);
        for(int i=0;i<n;i++){
            System.out.print(a[i] +" ");
        }
    

    }
}