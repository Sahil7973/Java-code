import java.util.*;
public class ArrayList0 {
    /**
     * @param args
     */
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(19);
        list.add(11);
        list.add(17);
        list.add(9);
        // System.out.println(list);
        // int idx1=1, idx2=4;
        // swap(list, idx1, idx2);
        // System.out.println(list);

        //sorting
        System.out.println(list);
        // Collections.sort(list);
        // System.out.println(list);

        //descending
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);

    }

    public static void swap(ArrayList<Integer> list, int idx1, int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }
}
