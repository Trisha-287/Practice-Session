package practice.session;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args){
        char[]a={'a','r','t','u','r','t','e'};
        for(int i=0;i<a.length;i++){
            int count=0;
            for(int j=0;j<a.length;j++){
                if(a[i]==a[j]){
                    count++;
                }
            }
            if(count==1){
                System.out.print(a[i]);
                break;
            }
        }
    }
}
