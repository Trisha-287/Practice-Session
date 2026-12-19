package practice.session;

public class LastEleOccuranceinArray {
    public static void main(String[] args){
        int a[]={1,2,3,4,5,6};
        int target=6;
        int index=-1;
        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                index=i;
            }
        }
        System.out.println("last ele occurance"+" "+index);
    }
}
