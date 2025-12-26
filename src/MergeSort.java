public class MergeSort {
    static long[] array;

    public static void main(String[] args) {
        array = new long[12];

        int count = 0;
        for (int i = 8; i > 0; i--) {
            array[count++] = i;
        }
        for (int i = 3; i < 7; i++) {
            array[count++] = i;
            if (count >= 12) break;
        }

        for(long a : array) {
            System.out.print(a+", ");
        }
        System.out.println();

        long[] temp = new long[12];
        mergeSort(temp,0,12);

        for(long a : array) {
            System.out.print(a+", ");
        }
        System.out.println();

    }

    private static void mergeSort(long[] temp, int start, int end) {
        if ( end - start <= 1 )
            return;
        else {
            int mid = start + (end - start) / 2;
            mergeSort(temp,start,mid);
            mergeSort(temp,mid,end);
            merge(temp, start, mid, end);
        }
    }

    private static void merge(long[] temp, int start, int mid, int end){
        int i = start, j = mid;

        for( int pos = start; pos < end; pos++ ) {
            if (i < mid && ( j >= end || array[i] <= array[j]))
                temp[pos] = array[i++];
            else
                temp[pos] = array[j++];
        }

        for( i = start; i < end; i++) {
            array[i] = temp[i];
        }
    }

}
