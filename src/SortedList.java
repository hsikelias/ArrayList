import java.util.ArrayList;

public class SortedList {
    private final ArrayList<String> list;
    public SortedList() {list = new ArrayList<>();}

    public int binarySearch(String value) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = list.get(mid).compareTo(value);

            if (comparison == 0) {
                return mid;
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -(low + 1);
    }

    public int add(String value) {
        int index = binarySearch(value);
        if (index < 0) {index = -(index + 1);}
        list.add(index, value);
        return index;
    }

    public String get(int index) {
        return list.get(index);
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public String toString() {
        return list.toString();
    }
}