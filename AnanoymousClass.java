package practice.session;

public class AnanoymousClass {
    public static void main(String[] args) {
        class1  c=new class1(){
            public void display(){
                System.out.println("updated display method");
            }
            public void add(){
                int a=1;int b=2;
                System.out.println(a+b);
            }
        };

        c.add();
        c.display();

    }
}
    class class1{
        public void show(){
            System.out.println("show method");
        }
        public void display(){
            System.out.println("method displey");
        }
        public  void add(){

        }


    }

