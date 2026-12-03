public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String x = "";
        if (str.length() % 2 == 0){
            for (int i = 0; i < (str.length() / 2); i++){
                if (!(str.substring(i*2,i*2+1).equals(" "))){
                    x = x + str.substring(i*2,i*2+1);
                }
            }   
        }else{
            for (int i = 0; i <= (str.length() / 2); i++){
                if (!(str.substring(i*2,i*2+1).equals(" "))){
                    x = x + str.substring(i*2,i*2+1);
                }
            }
        }
        return x;
    }

    public int halvingSteps(int num) {
        int x = 0;
        if (num < 0 && num != -1){
            while (num != -1){
                num = num / 2;
                x ++;
            }
        }else{
            if ( num > 1){
                while (num != 1){
                    num = num / 2;
                    x ++;
                }
            }
        }
        return x;
    }

    public double factorial(int num) {

        double x = (double) num;

        if (num != 0){
            for (int i = num-1; i > 0; i--){
                x = x * i;
            }
        }else{
            if (num < 0){
                for (int i = num+1; i < 0; i++){
                    x = x * i;
                }
            }else{
                x = 1.0;
            }
        }

        return x;
    }

    public String rightTriangle(int rows, String symbol) {
        String x = "";
        for (int i = 0; i < rows; i++){
            for (int j = 0; j <= i; j++){
                x = x + symbol;
            }
            x = x + "\n";
        }
        return x;
    }

}
