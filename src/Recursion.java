public class Recursion {
    public static void main(String[] args) {

        int[] sumMe = { 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89 };
        System.out.printf("Array Sum: %d\n", arraySum(sumMe, 0));

        int[] minMe = { 0, 1, 1, 2, 3, 5, 8, -42, 13, 21, 34, 55, 89 };
        System.out.printf("Array Min: %d\n", arrayMin(minMe, 0));

        String[] amISymmetric =  {
                "You can cage a swallow can't you but you can't swallow a cage can you",
                "I still say cS 1410 is my favorite class"
        };
        for (String test : amISymmetric) {
            String[] words = test.toLowerCase().split(" ");
            System.out.println();
            System.out.println(test);
            System.out.printf("Is word symmetric: %b\n", isWordSymmetric(words, 0, words.length - 1));
        }

        double[][] masses = {
                { 51.18 },
                { 55.90, 131.25 },
                { 69.05, 133.66, 132.82 },
                { 53.43, 139.61, 134.06, 121.63 }
        };
        System.out.println();
        System.out.println("--- Weight Pyramid ---");
        for (int row = 0; row < masses.length; row++) {
            for (int column = 0; column < masses[row].length; column++) {
                double weight = computePyramidWeights(masses, row, column);
                System.out.printf("%.2f ", weight);
            }
            System.out.println();
        }

        char[][] image = {
                {'*','*',' ',' ',' ',' ',' ',' ','*',' '},
                {' ','*',' ',' ',' ',' ',' ',' ','*',' '},
                {' ',' ',' ',' ',' ',' ','*','*',' ',' '},
                {' ','*',' ',' ','*','*','*',' ',' ',' '},
                {' ','*','*',' ','*',' ','*',' ','*',' '},
                {' ','*','*',' ','*','*','*','*','*','*'},
                {' ',' ',' ',' ',' ',' ',' ',' ','*',' '},
                {' ',' ',' ',' ',' ',' ',' ',' ','*',' '},
                {' ',' ',' ','*','*','*',' ',' ','*',' '},
                {' ',' ',' ',' ',' ','*',' ',' ','*',' '}
        };
        int howMany = howManyOrganisms(image);
        System.out.println();
        System.out.println("--- Labeled Organism Image ---");
        for (char[] line : image) {
            for (char item : line) {
                System.out.print(item);
            }
            System.out.println();
        }
        System.out.printf("There are %d organisms in the image.\n", howMany);

    }

    public static boolean isWordSymmetric(String[] words, int start, int end){
        if (start >= end){
            return true;
        }
        if ((words[start]).equalsIgnoreCase((words[end]))){
            return isWordSymmetric(words, start + 1, end - 1);
        }
        else{
            return false;
        }

    }

    // Recursive method for summing the array.
    public static long arraySum(int[] data, int position){
        try{
            if (data.length - position == 0){
                    return 0;
                }
                else{
                    return data[position] + arraySum(data, position + 1);
                }
        }
        catch (ArrayIndexOutOfBoundsException ex){
            return 0;
        }
    }


    // Helper method for finding the min.
    public static int arrayMin(int[] data, int position) {
        return arrayMin(data, position, data[position]);
    }
    // Recursive method for finding the min
    public static int arrayMin(int[] data, int position, int min){
        if (data[position] < min) {
            min = data[position];
        }
        if (position == data.length - 1){
            return min;
        }
        else{
            return arrayMin(data, position + 1, min);
        }
    }

    //Computes the weights of each point in the pyramid.
    public static double computePyramidWeights(double[][] masses, int row, int column){
        if (row < 0 || row > masses.length - 1 || column < 0 || column > masses[row].length - 1){
            return 0;
        } else {
            return masses[row][column] + computePyramidWeights(masses, row - 1, column) / 2 + computePyramidWeights(masses, row - 1, column - 1) / 2;
        }
    }

    //Method to get the number for how many organisms exist in an image.
    public static int howManyOrganisms(char[][] image){
        int howMany = 0;
        char organism = 'A';
        for (int x = 0; x < image.length; x++){
            for (int y = 0; y < image[x].length; y++){
                if (image[x][y] == '*'){
                    findOrganism(image, x, y, organism);
                    howMany++;
                    organism++;

                }
            }
        }
        return howMany;
    }

    private static void findOrganism (char[][] image, int x, int y, char organism){
        image[x][y] = organism;
        try {
            if (image[x + 1][y] == '*') {
                findOrganism(image, x + 1, y, organism);
            }
        }
        catch (ArrayIndexOutOfBoundsException ex){}
        try {
            if (image[x - 1][y] == '*') {
                findOrganism(image, x - 1, y, organism);
            }
        }
        catch (ArrayIndexOutOfBoundsException ex){}
        try {
            if (image[x][y + 1] == '*') {
                findOrganism(image, x, y + 1, organism);
            }
        }
        catch (ArrayIndexOutOfBoundsException ex){}
        try {
            if (image[x][y - 1] == '*') {
                findOrganism(image, x, y - 1, organism);
            }
        }
        catch (ArrayIndexOutOfBoundsException ex){}
    }
}
