package practice.session;
 class miscellaneous {
     public static void main(String[] args){
         int a=10;
         String b="Hello";
         System.out.println("ID: "+System.identityHashCode(a));
         System.out.println("Type of a:"+((Object)a).getClass());
         System.out.println("Type of b:"+b.getClass());
         System.out.println("Help: java provides information using documentation.");
     }}

