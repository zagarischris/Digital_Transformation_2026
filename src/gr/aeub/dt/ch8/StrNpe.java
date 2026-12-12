package gr.aeub.dt.ch8;

public class StrNpe {
    public static void main(String[] args) {
        String str = getOnString();

        if (str==null){
            System.out.println("String is null.");
            return;
        }
        System.out.println(str.length());
    }
    public static String getOnString(){
        return null;
    }
}
