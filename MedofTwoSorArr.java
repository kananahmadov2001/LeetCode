import java.util.Arrays;

public class MedofTwoSorArr {

  public static void main(String[] args) {
    int[] nums1 = { 1, 3, 5, 7, 8, 10 };
    int[] nums2 = { 2, 3, 4, 6, 9, 10, 11 };
    MedofTwoSorArr mtsa = new MedofTwoSorArr();
    double median = mtsa.findMedianSortedArrays(nums1, nums2);
    System.out.println(median);
  }

  // My approach: first merge the two arrays, then find the middle element
  // depending on the size of the merged array
  // complexity is O(m+n)

  public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    // first merging the given two sorted arrays
    int[] merged = new int[nums1.length + nums2.length];
    int i = 0;
    int j = 0;
    int k = 0;
    while (i < nums1.length && j < nums2.length) {
      if (nums1[i] <= nums2[j]) {
        merged[k] = nums1[i];
        k++;
        i++;
      } else {
        merged[k] = nums2[j];
        k++;
        j++;
      }
    }
    while (i < nums1.length) {
      merged[k] = nums1[i];
      k++;
      i++;
    }
    while (j < nums2.length) {
      merged[k] = nums2[j];
      k++;
      j++;
    }

    // now finding the median
    int middle = merged.length / 2;
    if (merged.length % 2 == 0) {
      return (merged[middle - 1] + merged[middle]) / 2.0;
    } else {
      return merged[middle];
    }
  }

  // ---------------------------------------------------------------------------------

  // Optimal Solution I found online -> using Binary Search with partition

  // public double findMedianSortedArrays(int[] nums1, int[] nums2) {
  // int n1 = nums1.length; // length of nums1
  // int n2 = nums2.length; // length of nums2
  // int n = n1 + n2; // total combined length

  // // Ensure binary search is on the smaller array for efficiency
  // if (n1 > n2)
  // return findMedianSortedArrays(nums2, nums1);

  // // Total elements on the left side of the partition
  // int left = (n1 + n2 + 1) / 2;
  // int low = 0;
  // int high = n1;

  // // Binary search in nums1
  // while (low <= high) {
  // int mid1 = low + (high - low) / 2; // partition index in nums1
  // int mid2 = left - mid1; // partition index in nums2

  // // Initialize values for edges of partitions
  // int l1 = Integer.MIN_VALUE; // left max in nums1
  // int l2 = Integer.MIN_VALUE; // left max in nums2
  // int r1 = Integer.MAX_VALUE; // right min in nums1
  // int r2 = Integer.MAX_VALUE; // right min in nums2

  // // If partition index not at the end, update right min
  // if (mid1 < n1)
  // r1 = nums1[mid1];
  // if (mid2 < n2)
  // r2 = nums2[mid2];
  // // If partition index not at the start, update left max
  // if (mid1 - 1 >= 0)
  // l1 = nums1[mid1 - 1];
  // if (mid2 - 1 >= 0)
  // l2 = nums2[mid2 - 1];

  // // Check if we found a valid partition
  // if (l1 <= r2 && l2 <= r1) {
  // // If total length is odd, median is max of left parts
  // if (n % 2 == 1)
  // return Math.max(l1, l2);
  // // If even, median is average of max left and min right
  // else
  // return (double) (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
  // }

  // // If l1 > r2, partition in nums1 is too far right → move left
  // if (l1 > r2)
  // high = mid1 - 1;
  // // Otherwise, partition is too far left → move right
  // else
  // low = mid1 + 1;
  // }

  // // Should never reach here if input arrays are sorted
  // return 0;
  // }

}
