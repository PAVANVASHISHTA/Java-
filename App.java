class Mobile{
     public void m1(){
         System.out.println("hi there");
     }
     public void m1(int a){
         System.out.println(a);
     }
     public void m1(double a){
         System.out.println(a);
     }
     public String m1(String message){
          return message;
     }
     public void m1(int x,String y){
         System.out.println(x+y);
     }
     public void m1(String y,int x){
         System.out.println(y+" "+x+"runs");
     }
}
class App{
    public static void main(String[] args){
        Mobile mobile=new Mobile();
        mobile.m1();
        mobile.m1(10);
        mobile.m1(95.5);
        System.out.println(mobile.m1("T20 world cup"));
        mobile.m1(18,"king for a reason.");
        mobile.m1("india won by",96);
   }
}
