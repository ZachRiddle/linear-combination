public class LinearCombination {

//Implement a method whose name is rowElementZero
//It takes two arrays of type double and returns an array of doubles.
//The returned array corresponds to a linear combination of the inputs 
//where the initial element of the returned array is zero.

    public static double[] rowelementZero(double[] listA, double[] listB) {
        double ratio = 1.0d;
        boolean listAlargest = listA[0] > listB[0];
        //this is used to track the largest first element of the list for the linear combination, 
        // being true if listA's first element is larger.
        if(listAlargest) { 
            ratio = listA[0]/listB[0]; 
        }
        else {
            ratio = listB[0]/listA[0];
        }
        //finds the ratio from the two initial elements, dividing the larger from the smaller.
        double[] linear = new double[listA.length];
        //making the new list to be returned, making it the length of listA
        //because of this, this method does not work if the lists are of different lengths.
        for(int i = 0; i < linear.length; i++) {
            double val = listAlargest? listB[i] * ratio: listA[i] * ratio;
            //the value to subtract to get 0 is equal to the smaller multiplied by the ratio.
            linear[i] = listAlargest? listA[i] - val: listB[i] - val;
            //handles the subtraction.
        }
        return linear;
        //returns the new list of doubles.
    }

    public static void main(String[] args) {
        int pass = 0; int fail = 0;
        double[] a = {3, 1, 4};
        double[] b = {6, 5, 1};
        double[] results = rowelementZero(a, b);
        if(results[0] == 0.0 && results[1] == 3.0 && results[2] == -7.0) pass++;
        else fail++;
        //testing example from assignment
        double[] c = {1, 2, 7, 8};
        double[] d = {4, 5, 5, 6};
        //another exmaple to prove it works
        double[] test = rowelementZero(c, d);
        if(test[0] == 0.0 && test[1] == -3.0 && test[2] == -23.0 && test[3] == -26.0) pass++;
        else fail++;
        System.out.println("Pass " + pass + "\n" + "Fail " + fail);
        //seems to work!
    }
}