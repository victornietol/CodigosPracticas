package org.example.estructurasDatos.ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class RepasoSencillo_Ord_Busq {
    public static void main(String[] args) {
        List<Integer> nums = ThreadLocalRandom.current()
                .ints(20, 1, 40+1)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println(nums);
        insertionSort(nums);
        System.out.println(nums);
    }

    public static void insertionSort(List<Integer> arr) {
        int j;
        int curr;
        for (int i=1; i<arr.size(); i++) {
            j = i-1;
            curr = arr.get(i);
            while (j>=0 && arr.get(j)>curr) {
                arr.set(j+1, arr.get(j--));
            }
            arr.set(j+1, curr);
        }
    }
}
