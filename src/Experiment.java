public class Experiment {

    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(arr);
        } else {
            sorter.advancedSort(arr);
        }

        long end = System.nanoTime();
        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();
        return end - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("\nArray size: " + size);

            int[] arr = sorter.generateRandomArray(size);

            // ❗ Binary Search үшін сорттау керек
            int[] sortedArr = arr.clone();
            sorter.advancedSort(sortedArr);

            int target = sortedArr[size / 2];

            int[] arr1 = arr.clone();
            int[] arr2 = arr.clone();

            long t1 = measureSortTime(arr1, "basic");
            long t2 = measureSortTime(arr2, "advanced");
            long t3 = measureSearchTime(sortedArr, target);

            System.out.println("Bubble Sort Time: " + t1);
            System.out.println("Merge Sort Time: " + t2);
            System.out.println("Binary Search Time: " + t3);
        }
    }
}