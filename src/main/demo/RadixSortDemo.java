package demo;

import java.util.Arrays;
import sorts.RadixSort;

/** A demo of RadixSort on the numbers the notes sort. */
public final class RadixSortDemo {

  private RadixSortDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    int[] numbers = {523, 418, 271, 509, 314, 162, 528};
    System.out.println("numbers before: " + Arrays.toString(numbers));

    // Expect [162, 271, 314, 418, 509, 523, 528].
    RadixSort.radixSort(numbers);
    System.out.println("numbers after:  " + Arrays.toString(numbers));
  }
}
