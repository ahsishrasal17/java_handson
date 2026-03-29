import com.sun.source.tree.Tree;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class ArrayRemoveDuplicateUnsorted {
    static void main() {
        int[] arr= {10,30,40,10,90,20,20,50,30,80};

        Set<Integer> set = new LinkedHashSet<>();
        for(int i=0; i<arr.length;i++){
            set.add(arr[i]);
        }
        System.out.println(set);
    }
}
