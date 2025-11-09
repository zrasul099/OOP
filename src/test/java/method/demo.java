package method;
class  Computer{
    public  void  playMusic(){
        System.out.println("music play");
    }
    public String getMePen(int s){
        return "pen";
    }
}
public class demo {
    public static void main(String[] args) {
        Computer comp = new Computer();
        comp.playMusic();
        String string  = comp.getMePen(10);
        System.out.println(string);
    }
}
