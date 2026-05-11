
    import java.util.ArrayList;

    public class Main {
        public static void main(String[] args) {

            ArrayList<Integer> nums = new ArrayList<>();

            nums.add(5);
            nums.add(1);
            nums.add(9);
            nums.add(3);
            nums.add(5);
            nums.add(78);
            nums.add(34);
            nums.add(21);
            nums.add(9);

            int target = 9;

            int index = linearSearch(nums, target);

            System.out.println(index);
        }

        public static int linearSearch(ArrayList<Integer> nums, int target) {

            for (int i = 0; i < nums.size(); i++) {
                if (nums.get(i) == target) {
                    return i;
                }
            }

            return -1;
        }
    }

