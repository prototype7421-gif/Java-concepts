enum status{
    running,failed,pending;
}
public class enu {
    public static void main(String[] args) {
       
        status s[] = status.values();
        for( status ss: s){
        System.out.println(ss);
    }
}
}
