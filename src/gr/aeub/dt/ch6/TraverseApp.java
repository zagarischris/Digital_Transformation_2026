package gr.aeub.dt.ch6;

public class TraverseApp {
    public static void main(String[] args) {

        int[] scores = {10, 20, 30, 40, 50};

        //Traverse - to iterate over the array elements

        for (int i = 0; i < scores.length; i++){
            System.out.print(scores[i] + " ");
        }
        System.out.println();
        //enhanced for without index, we dont have access to the index
        for (int score : scores){
            System.out.print(score + " ");
        }
    }
}
