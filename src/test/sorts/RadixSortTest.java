package sorts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/** Tests for radix sort. */
public class RadixSortTest {

  // Sorts a copy of input and checks it against expected.
  private void check(int[] input, int[] expected) {
    int[] arr = input.clone();
    RadixSort.radixSort(arr);
    assertArrayEquals(expected, arr);
  }

  @Test
  public void emptyArrayStaysEmpty() {
    check(new int[] {}, new int[] {});
  }

  @Test
  public void singleValueStaysPut() {
    check(new int[] {528}, new int[] {528});
  }

  @Test
  public void allZerosStayTheSame() {
    check(new int[] {0, 0, 0}, new int[] {0, 0, 0});
  }

  @Test
  public void oneDigitValuesGetSorted() {
    check(new int[] {7, 3, 9, 0, 5}, new int[] {0, 3, 5, 7, 9});
  }

  @Test
  public void exampleGetsSorted() {
    check(new int[] {523, 418, 271, 509, 314, 162, 528},
        new int[] {162, 271, 314, 418, 509, 523, 528});
  }

  @Test
  public void valuesWithFewerDigitsGetSorted() {
    check(new int[] {528, 42, 162, 7, 100}, new int[] {7, 42, 100, 162, 528});
  }

  @Test
  public void valuesWithZeroDigitsGetSorted() {
    check(new int[] {509, 90, 500, 9, 900}, new int[] {9, 90, 500, 509, 900});
  }

  @Test
  public void duplicateValuesGetSorted() {
    check(new int[] {314, 52, 314, 9, 52}, new int[] {9, 52, 52, 314, 314});
  }

  @Test
  public void largestIntGetsSorted() {
    check(new int[] {Integer.MAX_VALUE, 0, 1000000000, 999999999},
        new int[] {0, 999999999, 1000000000, Integer.MAX_VALUE});
  }

  @Test
  public void largeArrayGetsSorted() {
    int[] input = new int[1000];
    int[] expected = new int[1000];
    for (int i = 0; i < input.length; i++) {
      input[i] = 999 - i;
      expected[i] = i;
    }
    check(input, expected);
  }
}
