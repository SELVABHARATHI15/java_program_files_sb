abstract class kkr{
    void printer(){
        System.out.println("helo mf");
    }
}
class ipl extends kkr{
    void goal(){
        System.out.println("5 cup");
    }
}
class Abstrct{
    public static void main(String[] args) {
        System.out.println("welcome mf");
        ipl ipl = new ipl();
        ipl.goal();
        ipl.printer();
    }
}