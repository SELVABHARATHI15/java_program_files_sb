class jjk{
    void gojo(){
        System.out.println("infinity");
    }
    int add(int a,int b){
        return (a+b);
    }
    int add(int a,int b,int c){
        return (a+b+c);
    }
}
class anime extends jjk{
    @Override
    void gojo(){
        System.out.println("yuta sensei");
    }
}
class Poly{
    public static void main(String[] args) {
        anime a = new anime();
        a.gojo();
        System.out.println("Addition(2): "+a.add(2,3));
        System.out.println("Addition(3): "+a.add(2,3,4));
    }
}