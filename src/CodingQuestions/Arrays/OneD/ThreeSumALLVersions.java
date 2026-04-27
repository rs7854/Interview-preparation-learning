package CodingQuestions.Arrays.OneD;

import java.util.*;

public class ThreeSumALLVersions {

    private static int[] findThreeSumV1(int[] arr, int target) {

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        return new int[]{i, j, k};
                    }
                }
            }
        }
        return null;
    }

    private static List<List<Integer>> findThreeSumUniqueIndices(int[] arr, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Set<Integer> usedIndices = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (usedIndices.contains(i)) continue;

            for (int j = i + 1; j < arr.length; j++) {
                if (usedIndices.contains(j)) continue;

                for (int k = j + 1; k < arr.length; k++) {
                    if (usedIndices.contains(k)) continue;

                    if (arr[i] + arr[j] + arr[k] == target) {
                        ans.add(Arrays.asList(i, j, k));
                        // Mark these indices as used so they can't be reused
                        usedIndices.add(i);
                        usedIndices.add(j);
                        usedIndices.add(k);
                        // break out to avoid overlapping triplets
                        break;
                    }
                }
                if (usedIndices.contains(i)) break;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 80, 60, 30, 50, 10, 20, 30};
        int target = 60;
        System.out.println(Arrays.toString(findThreeSumV1(arr, target)));
        System.out.println(findThreeSumUniqueIndices(arr, target));

    }
}
