public class BubbleSort{
    // Bubblesort Implementierung in main Methode
    public static void main(String[] args){
        int[] array = new int[args.length]; 
        //args in neues Array übertragen
        for (int i = 0;i<args.length;i++){
            array[i] = Integer.parseInt(args[i]); 
        }
        // neues Array mit Bubblesort sortieren
        for (int i = 0; i<array.length -1; i++){
            for (int j = 0; j<array.length - 1 - i; j++){
                if (array[j] > array[j + 1]){
                    int temp = array[j]; 
                    array[j] = array[j + 1];
                    array[j + 1] = temp; 
                }
            }
        }
        // sortiertes Array ausgeben
        for (int i = 0; i < array.length; i++){
            IO.print(array[i] + (i < array.length -1 ? " " : ""));
        }
        System.out.println(); 
    }
}