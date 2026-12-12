package gr.aeub.dt.ch7;

public class StrSubstring {
    public static void main(String[] args) {

        String s = "Coding is Fun!";
        String coding = s.substring(0, 6);
        String isAFun = s.substring(7);


        System.out.println(coding); //Output: Coding
        System.out.println(isAFun); //  output : is fun!
    }
}
