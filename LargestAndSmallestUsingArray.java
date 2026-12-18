package practice.session;

public class LargestAndSmallestUsingArray {
    public static void main(String[] args){
        int arr[]={20,3,4,1,0,23,45,678,1000};
        int smallest=arr[0];
        int largest=arr[0];
        for(int i=0;i< arr.length;i++){
            if(arr[i]<smallest){
                smallest = arr[i];
            }
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
System.out.println("smallest num is:"+smallest);
        System.out.println("largest num is"+largest);
    }
}
