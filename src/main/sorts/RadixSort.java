package sorts;

/** Radix sort for whole numbers. */
public final class RadixSort {

  private RadixSort() {
    // This class should not be instantiated!
  }

  // Sorts arr in ascending order. Assumes every value in arr is 0 or more,
  // and does not check it.
  public static void radixSort(int[] arr) {
    // find the largest value
    int max = 0;
    for (int value : arr) {
      if (value > max) {
        max = value;
      }
    }

    // count its digits
    int digits = 0;
    while (max > 0) {
      max = max / 10;
      digits++;
    }

    // one pass for each digit
    int place = 1;
    for (int pass = 0; pass < digits; pass++) {
      countingSortByDigit(arr, place);
      place = place * 10;
    }
  }

  // Sorts arr stably by the digit (value / place) % 10 of each value.
  private static void countingSortByDigit(int[] arr, int place) {
    // count
    int[] count = new int[10];
    for (int value : arr) {
      count[(value / place) % 10]++;
    }

    // where each digit starts
    int[] next = new int[10];
    for (int digit = 1; digit < 10; digit++) {
      next[digit] = next[digit - 1] + count[digit - 1];
    }

    // place each value
    int[] output = new int[arr.length];
    for (int value : arr) {
      int digit = (value / place) % 10;
      output[next[digit]++] = value;
    }

    // copy back
    for (int i = 0; i < arr.length; i++) {
      arr[i] = output[i];
    }
  }
}
