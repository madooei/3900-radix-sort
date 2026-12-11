# Radix Sort

`RadixSort` sorts whole numbers that are `0` or more one digit at a time, from the last digit to the first. Each pass is a stable counting sort with the digit as the key. A JUnit suite checks the sort.

## Prerequisites

- JDK 17+
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      sorts/
        RadixSort.java            # radix sort with a stable counting sort per digit
      demo/                       # one demo per class you implement
        RadixSortDemo.java
    test/
      sorts/
        RadixSortTest.java
  scripts/
    test.sh                       # compile and run the JUnit tests
    run.sh                        # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh sorts.RadixSortTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.RadixSortDemo` — compiles everything and runs the demo.

## Contents

- `sorts.RadixSort` — `radixSort(arr)` for values that are `0` or more, and the private helper `countingSortByDigit(arr, place)`, which makes one pass.
- `sorts.RadixSortTest` — the tests for `radixSort`. The helper is private, so the tests check it through `radixSort`.
- `demo.RadixSortDemo` — a demo on the seven numbers from the notes.
