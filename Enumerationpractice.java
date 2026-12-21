package practice.session;

import java.util.Enumeration;
import java.util.Vector;

public class Enumerationpractice {
    public static void main(String[] args){
Vector<Integer> v=new Vector<>();
v.add(1);
v.add(2);
v.add(3);
Enumeration <Integer> n=v.elements();
while(n.hasMoreElements()){
    System.out.println(n.nextElement());
}
    }
}
